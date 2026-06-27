package br.com.llmcodereview.experiment.service;

import br.com.llmcodereview.experiment.dto.response.AsyncRunExperimentResponse;
import br.com.llmcodereview.experiment.dto.request.RunExperimentRequest;
import br.com.llmcodereview.experiment.dto.response.RunExperimentResponse;
import br.com.llmcodereview.experiment.domain.ExperimentRunResult;
import br.com.llmcodereview.experiment.prompt.ContextCrBenchPromptBuilder;
import br.com.llmcodereview.experiment.prompt.PromptPair;
import br.com.llmcodereview.experiment.repository.ExperimentRunResultRepository;
import br.com.llmcodereview.llm.LlmProvider;
import br.com.llmcodereview.llm.LlmProviderSettingsResolver;
import br.com.llmcodereview.llm.OpenAiCompatibleClient;
import br.com.llmcodereview.llm.OllamaClient;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.task.TaskExecutor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

@Service
public class ExperimentRunService {

    private static final Logger log = LoggerFactory.getLogger(ExperimentRunService.class);

    private final ObjectMapper objectMapper;
    private final ContextCrBenchPromptBuilder promptBuilder;
    private final OllamaClient ollamaClient;
    private final OpenAiCompatibleClient openAiCompatibleClient;
    private final ExperimentRunResultRepository repository;
    private final ExperimentRunProgressTracker progressTracker;
    private final TaskExecutor taskExecutor;
    private final RepositoryContextService repositoryContextService;
    private final ExperimentRunResultFactory resultFactory;
    private final LlmProviderSettingsResolver providerSettingsResolver;

    public ExperimentRunService(
            ObjectMapper objectMapper,
            ContextCrBenchPromptBuilder promptBuilder,
            OllamaClient ollamaClient,
            OpenAiCompatibleClient openAiCompatibleClient,
            ExperimentRunResultRepository repository,
            ExperimentRunProgressTracker progressTracker,
            TaskExecutor taskExecutor,
            RepositoryContextService repositoryContextService,
            ExperimentRunResultFactory resultFactory,
            LlmProviderSettingsResolver providerSettingsResolver
    ) {
        this.objectMapper = objectMapper;
        this.promptBuilder = promptBuilder;
        this.ollamaClient = ollamaClient;
        this.openAiCompatibleClient = openAiCompatibleClient;
        this.repository = repository;
        this.progressTracker = progressTracker;
        this.taskExecutor = taskExecutor;
        this.repositoryContextService = repositoryContextService;
        this.resultFactory = resultFactory;
        this.providerSettingsResolver = providerSettingsResolver;
    }

    @Transactional
    public RunExperimentResponse run(RunExperimentRequest request) throws IOException {
        PreparedRun preparedRun = prepareRun(request);
        progressTracker.startRun(preparedRun.runId(), request, preparedRun.datasetName(), preparedRun.files().size());
        try {
            RunExperimentResponse response = executePreparedRun(preparedRun, request);
            progressTracker.complete(preparedRun.runId());
            return response;
        } catch (Exception ex) {
            progressTracker.fail(preparedRun.runId(), asException(ex));
            throw ex;
        }
    }

    public AsyncRunExperimentResponse runAsync(RunExperimentRequest request) throws IOException {
        PreparedRun preparedRun = prepareRun(request);
        progressTracker.startRun(preparedRun.runId(), request, preparedRun.datasetName(), preparedRun.files().size());

        taskExecutor.execute(() -> {
            try {
                executePreparedRun(preparedRun, request);
                progressTracker.complete(preparedRun.runId());
            } catch (Exception ex) {
                progressTracker.fail(preparedRun.runId(), asException(ex));
                log.error("Async ContextCRBench run failed: runId={}", preparedRun.runId(), ex);
            }
        });

        return new AsyncRunExperimentResponse(
                preparedRun.runId(),
                "RUNNING",
                preparedRun.files().size(),
                preparedRun.datasetName(),
                request.task(),
                request.contextType(),
                request.modelName(),
                request.modelKey()
        );
    }

    private PreparedRun prepareRun(RunExperimentRequest request) throws IOException {
        Path finalJsonDir = Path.of(request.finalJsonDir()).toAbsolutePath().normalize();
        if (!Files.isDirectory(finalJsonDir)) {
            throw new IllegalArgumentException("finalJsonDir is not a directory: " + finalJsonDir);
        }

        String datasetName = request.datasetName() == null || request.datasetName().isBlank()
                ? "ContextCRBench-final_json"
                : request.datasetName();
        double temperature = request.temperature() == null ? 0.0 : request.temperature();
        String runId = UUID.randomUUID().toString();
        LlmProvider provider = LlmProvider.fromRequest(request.provider());

        List<Path> files;
        try (Stream<Path> stream = Files.list(finalJsonDir)) {
            Stream<Path> sorted = stream
                    .filter(path -> path.getFileName().toString().endsWith(".json"))
                    .sorted(Comparator.comparingInt(this::jsonNumericStem));
            if (request.limit() != null && request.limit() > 0) {
                sorted = sorted.limit(request.limit());
            }
            files = sorted.toList();
        }

        log.info(
                "Starting ContextCRBench run: runId={}, datasetName={}, task={}, contextType={}, provider={}, modelName={}, modelKey={}, finalJsonDir={}, limit={}, temperature={}, numCtx={}",
                runId,
                datasetName,
                request.task(),
                request.contextType(),
                provider,
                request.modelName(),
                request.modelKey(),
                finalJsonDir,
                request.limit(),
                temperature,
                request.numCtx()
        );
        log.info("Found {} dataset item(s) to process for runId={}", files.size(), runId);

        return new PreparedRun(runId, finalJsonDir, datasetName, temperature, files);
    }

    private RunExperimentResponse executePreparedRun(PreparedRun preparedRun, RunExperimentRequest request) throws IOException {
        Instant runStartedAt = Instant.now();
        int saved = 0;
        LlmProvider provider = LlmProvider.fromRequest(request.provider());
        LlmProviderSettingsResolver.ProviderSettings providerSettings = providerSettingsResolver.resolve(provider);
        for (Path file : preparedRun.files()) {
            JsonNode data = objectMapper.readTree(file.toFile());
            String datasetItemId = requiredText(data, "id");
            progressTracker.markItemStarted(preparedRun.runId(), datasetItemId, saved + 1, preparedRun.files().size());
            log.info(
                    "Processing dataset item {}/{}: runId={}, id={}, file={}",
                    saved + 1,
                    preparedRun.files().size(),
                    preparedRun.runId(),
                    datasetItemId,
                    file.getFileName()
            );

            PromptPair prompt = promptBuilder.build(data, request.task(), request.contextType());
            String systemPrompt = prompt.systemPrompt();
            String backend = staticBackend(provider, false);
            if (usesStaticRepoContext(request)) {
                String repoFullName = requiredText(data, "full_name");
                RepositoryContext repoContext = repositoryContextService.findContext(repoFullName);
                systemPrompt = appendStaticRepositoryContext(systemPrompt, repoContext.content());
                backend = staticBackend(provider, true);
            }
            log.debug(
                    "Built prompt for item id={}, runId={}: systemPromptChars={}, userPromptChars={}",
                    datasetItemId,
                    preparedRun.runId(),
                    systemPrompt.length(),
                    prompt.userPrompt().length()
            );

            progressTracker.markModelCall(preparedRun.runId(), datasetItemId);
            Instant startedAt = Instant.now();
            String response = switch (provider) {
                case OLLAMA -> ollamaClient.chat(
                        request.modelName(),
                        systemPrompt,
                        prompt.userPrompt(),
                        preparedRun.temperature(),
                        request.numCtx()
                );
                case DASHSCOPE, OPENAI -> openAiCompatibleClient.chat(
                        providerSettings,
                        request.modelName(),
                        systemPrompt,
                        prompt.userPrompt(),
                        preparedRun.temperature(),
                        request.numCtx()
                );
            };
            double latencySeconds = Duration.between(startedAt, Instant.now()).toMillis() / 1000.0;
            log.info(
                    "Model response received: runId={}, id={}, latencySeconds={}, responseChars={}",
                    preparedRun.runId(),
                    datasetItemId,
                    latencySeconds,
                    response.length()
            );

            ExperimentRunResult result = resultFactory.create(
                    preparedRun.runId(),
                    preparedRun.datasetName(),
                    data,
                    file,
                    request.task(),
                    request.contextType(),
                    backend,
                    request.modelName(),
                    request.modelKey(),
                    preparedRun.temperature(),
                    request.numCtx(),
                    systemPrompt,
                    prompt.userPrompt(),
                    response,
                    latencySeconds
            );
            ExperimentRunResult savedResult = repository.save(result);
            saved++;
            progressTracker.markItemSaved(preparedRun.runId());
            log.info(
                    "Saved experiment result: databaseId={}, runId={}, datasetItemId={}, progress={}/{}",
                    savedResult.getId(),
                    preparedRun.runId(),
                    datasetItemId,
                    saved,
                    preparedRun.files().size()
            );
        }

        double totalSeconds = Duration.between(runStartedAt, Instant.now()).toMillis() / 1000.0;
        log.info(
                "Finished ContextCRBench run: runId={}, saved={}, datasetName={}, task={}, contextType={}, modelName={}, totalSeconds={}",
                preparedRun.runId(),
                saved,
                preparedRun.datasetName(),
                request.task(),
                request.contextType(),
                request.modelName(),
                totalSeconds
        );

        return new RunExperimentResponse(
                saved,
                preparedRun.runId(),
                preparedRun.datasetName(),
                request.task(),
                request.contextType(),
                request.modelName(),
                request.modelKey()
        );
    }

    private int jsonNumericStem(Path path) {
        String fileName = path.getFileName().toString();
        String stem = fileName.substring(0, fileName.length() - ".json".length());
        return Integer.parseInt(stem);
    }

    private String requiredText(JsonNode data, String fieldName) {
        JsonNode value = data.get(fieldName);
        if (value == null || value.isNull()) {
            throw new IllegalArgumentException("Missing required dataset field: " + fieldName);
        }
        return value.asText();
    }

    private boolean usesStaticRepoContext(RunExperimentRequest request) {
        return "STATIC".equalsIgnoreCase(request.repoContextMode());
    }

    private String staticBackend(LlmProvider provider, boolean withRepoContext) {
        return switch (provider) {
            case OLLAMA -> withRepoContext ? "ollama-static-repo" : "ollama";
            case DASHSCOPE -> withRepoContext ? "dashscope-static-repo" : "dashscope";
            case OPENAI -> withRepoContext ? "openai-static-repo" : "openai";
        };
    }

    private String appendStaticRepositoryContext(String systemPrompt, String repoContext) {
        return systemPrompt
                + "\n\nAdditionally, consider the following repository-level technical context and architectural guidelines:\n"
                + "=== REPOSITORY CONTEXT ===\n"
                + repoContext
                + "\n=== END REPOSITORY CONTEXT ===";
    }

    private Exception asException(Exception ex) {
        return ex;
    }

    private Exception asException(Throwable throwable) {
        return throwable instanceof Exception ex ? ex : new RuntimeException(throwable);
    }

    private record PreparedRun(
            String runId,
            Path finalJsonDir,
            String datasetName,
            double temperature,
            List<Path> files
    ) {
    }
}
