package br.com.llmcodereview.experiment.agent;

import br.com.llmcodereview.experiment.dto.response.AsyncRunExperimentResponse;
import br.com.llmcodereview.experiment.dto.request.RunExperimentRequest;
import br.com.llmcodereview.experiment.dto.response.RunExperimentResponse;
import br.com.llmcodereview.experiment.domain.ExperimentRunResult;
import br.com.llmcodereview.experiment.domain.ExperimentToolCallTrace;
import br.com.llmcodereview.experiment.prompt.ContextCrBenchPromptBuilder;
import br.com.llmcodereview.experiment.prompt.PromptPair;
import br.com.llmcodereview.experiment.repository.ExperimentRunResultRepository;
import br.com.llmcodereview.experiment.repository.ExperimentToolCallTraceRepository;
import br.com.llmcodereview.experiment.service.ExperimentRunResultFactory;
import br.com.llmcodereview.experiment.service.ExperimentRunProgressTracker;
import br.com.llmcodereview.experiment.service.RepositoryContext;
import br.com.llmcodereview.experiment.service.RepositoryContextService;
import br.com.llmcodereview.llm.LlmProvider;
import br.com.llmcodereview.llm.LlmProviderSettingsResolver;
import br.com.llmcodereview.llm.OllamaProperties;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;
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
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

@Service
public class AgenticExperimentRunService {

    private static final Logger log = LoggerFactory.getLogger(AgenticExperimentRunService.class);
    private static final Pattern CODE_BLOCK_PATTERN = Pattern.compile("```(?:\\w+)?[ \\t]*\\n(.*?)```", Pattern.DOTALL);
    private static final Pattern FOCUS_TOKEN_PATTERN = Pattern.compile("[A-Za-z][A-Za-z0-9_\\-]{2,}");
    private static final Set<String> FOCUS_STOPWORDS = Set.of(
            "the", "and", "for", "with", "that", "this", "from", "into", "when", "where",
            "have", "has", "was", "were", "will", "would", "should", "could", "only", "then",
            "line", "lines", "code", "diff", "pull", "request", "issue", "json", "task"
    );

    private final ObjectMapper objectMapper;
    private final ContextCrBenchPromptBuilder promptBuilder;
    private final OllamaProperties ollamaProperties;
    private final ExperimentRunResultRepository repository;
    private final ExperimentToolCallTraceRepository toolCallTraceRepository;
    private final ExperimentRunProgressTracker progressTracker;
    private final TaskExecutor taskExecutor;
    private final RepositoryContextService repositoryContextService;
    private final ExperimentRunResultFactory resultFactory;
    private final LlmProviderSettingsResolver providerSettingsResolver;

    public AgenticExperimentRunService(
            ObjectMapper objectMapper,
            ContextCrBenchPromptBuilder promptBuilder,
            OllamaProperties ollamaProperties,
            ExperimentRunResultRepository repository,
            ExperimentToolCallTraceRepository toolCallTraceRepository,
            ExperimentRunProgressTracker progressTracker,
            TaskExecutor taskExecutor,
            RepositoryContextService repositoryContextService,
            ExperimentRunResultFactory resultFactory,
            LlmProviderSettingsResolver providerSettingsResolver
    ) {
        this.objectMapper = objectMapper;
        this.promptBuilder = promptBuilder;
        this.ollamaProperties = ollamaProperties;
        this.repository = repository;
        this.toolCallTraceRepository = toolCallTraceRepository;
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
                log.error("Async ContextCRBench Agentic run failed: runId={}", preparedRun.runId(), ex);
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
                ? "ContextCRBench-Agentic"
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
                "Starting Agentic ContextCRBench run: runId={}, datasetName={}, task={}, contextType={}, provider={}, modelName={}, modelKey={}, finalJsonDir={}, limit={}, temperature={}, numCtx={}",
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

        return new PreparedRun(runId, finalJsonDir, datasetName, temperature, files);
    }

    private RunExperimentResponse executePreparedRun(PreparedRun preparedRun, RunExperimentRequest request) throws IOException {
        Instant runStartedAt = Instant.now();
        int saved = 0;
        LlmProvider provider = LlmProvider.fromRequest(request.provider());
        
        ChatLanguageModel chatModel = buildChatModel(request, preparedRun);

        for (Path file : preparedRun.files()) {
            JsonNode data = objectMapper.readTree(file.toFile());
            String datasetItemId = requiredText(data, "id");
            progressTracker.markItemStarted(preparedRun.runId(), datasetItemId, saved + 1, preparedRun.files().size());
            
            // Generate standard prompts
            PromptPair prompt = promptBuilder.build(data, request.task(), request.contextType());
            
            // --- AGENTIC ENHANCEMENT: Fetch the repo context markdown ---
            String repoFullName = requiredText(data, "full_name");
            RepositoryContext repoContext = repositoryContextService.findContext(repoFullName);
            String backend = agenticBackend(provider);

            // 2. Create the AI Service Agent with Repository Tools for THIS file
            RepositoryTools tools = new RepositoryTools(repoContext.content());
            String retrievedRepoBrief = buildRetrievedRepoBrief(tools, request.task(), data, prompt);
            String systemPromptWithBrief = augmentSystemPrompt(prompt.systemPrompt(), retrievedRepoBrief);
            AiCodeReviewer reviewer = AiServices.builder(AiCodeReviewer.class)
                    .chatLanguageModel(chatModel)
                    .tools(tools)
                    .build();
            AiMergeDecisionVerifier verifier = AiServices.builder(AiMergeDecisionVerifier.class)
                    .chatLanguageModel(chatModel)
                    .tools(tools)
                    .build();

            progressTracker.markModelCall(preparedRun.runId(), datasetItemId);
            Instant startedAt = Instant.now();
            
            // 3. Agent Execution
            String responseText = reviewer.reviewCode(
                systemPromptWithBrief,
                prompt.userPrompt()
            );
            responseText = maybeVerifyPositiveTask1Decision(
                    request.task(),
                    verifier,
                    systemPromptWithBrief,
                    prompt.userPrompt(),
                    responseText,
                    preparedRun.runId(),
                    datasetItemId
            );

            double latencySeconds = Duration.between(startedAt, Instant.now()).toMillis() / 1000.0;
            log.info(
                    "Agentic Model response received: runId={}, id={}, latencySeconds={}, responseChars={}",
                    preparedRun.runId(),
                    datasetItemId,
                    latencySeconds,
                    responseText.length()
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
                    systemPromptWithBrief
                            + "\n\n[Included Repo Context Length: " + repoContext.contentChars() + " chars, sha256=" + repoContext.contentSha256() + "]",
                    prompt.userPrompt(),
                    responseText,
                    latencySeconds
            );
            ExperimentRunResult savedResult = repository.save(result);
            saveToolCallTraces(preparedRun, request, datasetItemId, repoFullName, repoContext, backend, savedResult, tools);
            saved++;
            progressTracker.markItemSaved(preparedRun.runId());
        }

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

    private ChatLanguageModel buildChatModel(RunExperimentRequest request, PreparedRun preparedRun) {
        LlmProvider provider = LlmProvider.fromRequest(request.provider());
        return switch (provider) {
            case OLLAMA -> {
                OllamaChatModel.OllamaChatModelBuilder builder = OllamaChatModel.builder()
                        .baseUrl(ollamaProperties.getBaseUrl())
                        .modelName(request.modelName())
                        .temperature(preparedRun.temperature())
                        .timeout(Duration.ofSeconds(ollamaProperties.getTimeoutSeconds()))
                        .maxRetries(ollamaProperties.getMaxRetries());

                if (request.numCtx() != null && request.numCtx() > 0) {
                    builder.numCtx(request.numCtx());
                }

                yield builder.build();
            }
            case DASHSCOPE, OPENAI -> {
                LlmProviderSettingsResolver.ProviderSettings settings = providerSettingsResolver.resolve(provider);
                yield OpenAiChatModel.builder()
                        .baseUrl(settings.baseUrl())
                        .apiKey(settings.apiKey())
                        .modelName(request.modelName())
                        .temperature(preparedRun.temperature())
                        .timeout(Duration.ofSeconds(settings.timeoutSeconds()))
                        .maxRetries(settings.maxRetries())
                        .build();
            }
        };
    }

    private String agenticBackend(LlmProvider provider) {
        return switch (provider) {
            case OLLAMA -> "langchain4j-ollama-agentic-repo";
            case DASHSCOPE -> "langchain4j-dashscope-agentic-repo";
            case OPENAI -> "langchain4j-openai-agentic-repo";
        };
    }

    private String augmentSystemPrompt(String baseSystemPrompt, String retrievedRepoBrief) {
        return baseSystemPrompt
                + "\n\nRepository review brief pre-retrieved for this item:\n"
                + retrievedRepoBrief
                + "\n\nUse repository tools only if you need additional details beyond the brief above.";
    }

    private String maybeVerifyPositiveTask1Decision(
            Integer task,
            AiMergeDecisionVerifier verifier,
            String systemPrompt,
            String userPrompt,
            String initialResponseText,
            String runId,
            String datasetItemId
    ) {
        if (task == null || task != 1) {
            return initialResponseText;
        }

        Boolean initialDecision = extractBooleanField(initialResponseText, "is_merged");
        if (!Boolean.TRUE.equals(initialDecision)) {
            return initialResponseText;
        }

        String verifierResponse = verifier.verifyPositiveDecision(systemPrompt, userPrompt, initialResponseText);
        Boolean verifiedDecision = extractBooleanField(verifierResponse, "is_merged");
        Boolean hasBlocker = extractBooleanField(verifierResponse, "has_blocker");
        String confidence = extractTextField(verifierResponse, "blocker_confidence");
        boolean highConfidenceBlocker = Boolean.TRUE.equals(hasBlocker)
                && "high".equalsIgnoreCase(confidence)
                && Boolean.FALSE.equals(verifiedDecision);

        if (highConfidenceBlocker) {
            log.info(
                    "Calibrated merge verifier overturned positive decision: runId={}, datasetItemId={}, confidence={}",
                    runId,
                    datasetItemId,
                    confidence
            );
            return verifierResponse;
        }

        log.info(
                "Calibrated merge verifier kept original positive decision: runId={}, datasetItemId={}, confidence={}",
                runId,
                datasetItemId,
                confidence
        );
        return initialResponseText;
    }

    private String buildRetrievedRepoBrief(
            RepositoryTools tools,
            Integer task,
            JsonNode data,
            PromptPair prompt
    ) {
        String focus = buildFocusQuery(task, data, prompt);
        return tools.prepareRepositoryReviewBrief(focus);
    }

    private String buildFocusQuery(Integer task, JsonNode data, PromptPair prompt) {
        LinkedHashSet<String> terms = new LinkedHashSet<>();
        switch (task) {
            case 1 -> addTerms(terms, "merge review quality correctness tests bug breaking change validation");
            case 2 -> addTerms(terms, "defect localization changed lines validation null exception bug performance");
            case 3 -> addTerms(terms, "review comment wording style naming docs tests bug explanation");
            default -> addTerms(terms, "review quality");
        }

        addTerms(terms, requiredText(data, "lang"));
        addTerms(terms, optionalText(data, "issue_title"));
        addTerms(terms, optionalText(data, "pr_title"));
        addTerms(terms, optionalText(data, "diff_hunk_head"));
        addTerms(terms, prompt.userPrompt());

        return String.join(" ", terms.stream().limit(14).toList());
    }

    private void addTerms(Set<String> target, String text) {
        if (text == null || text.isBlank()) {
            return;
        }
        Matcher matcher = FOCUS_TOKEN_PATTERN.matcher(text.toLowerCase(Locale.ROOT));
        while (matcher.find()) {
            String token = matcher.group();
            if (!FOCUS_STOPWORDS.contains(token)) {
                target.add(token);
            }
            if (target.size() >= 20) {
                return;
            }
        }
    }

    private String optionalText(JsonNode data, String fieldName) {
        JsonNode value = data.get(fieldName);
        return value == null || value.isNull() ? "" : value.asText();
    }

    private Boolean extractBooleanField(String text, String fieldName) {
        JsonNode node = parseJson(text);
        if (node == null) {
            return null;
        }
        if (node.isBoolean() && "is_merged".equals(fieldName)) {
            return node.asBoolean();
        }
        JsonNode value = node.get(fieldName);
        return value != null && value.isBoolean() ? value.asBoolean() : null;
    }

    private String extractTextField(String text, String fieldName) {
        JsonNode node = parseJson(text);
        if (node == null) {
            return null;
        }
        JsonNode value = node.get(fieldName);
        return value != null && value.isTextual() ? value.asText() : null;
    }

    private JsonNode parseJson(String text) {
        if (text == null || text.isBlank()) {
            return null;
        }
        try {
            return objectMapper.readTree(stripCodeFence(text));
        } catch (Exception ex) {
            return null;
        }
    }

    private String stripCodeFence(String text) {
        String cleanText = text.trim();
        Matcher matcher = CODE_BLOCK_PATTERN.matcher(cleanText);
        return matcher.find() ? matcher.group(1).trim() : cleanText;
    }

    private void saveToolCallTraces(
            PreparedRun preparedRun,
            RunExperimentRequest request,
            String datasetItemId,
            String repoFullName,
            RepositoryContext repoContext,
            String backend,
            ExperimentRunResult savedResult,
            RepositoryTools tools
    ) {
        List<ExperimentToolCallTrace> traces = tools.toolCalls().stream()
                .map(toolCall -> new ExperimentToolCallTrace(
                        preparedRun.runId(),
                        savedResult.getId(),
                        datasetItemId,
                        request.task(),
                        request.contextType(),
                        backend,
                        repoFullName,
                        repoContext.fileName(),
                        repoContext.path(),
                        repoContext.found(),
                        repoContext.contentChars(),
                        repoContext.contentSha256(),
                        toolCall.toolName(),
                        toolCall.input(),
                        toolCall.outputChars(),
                        toolCall.outputSha256(),
                        toolCall.outputPreview(),
                        toolCall.durationMillis(),
                        toolCall.calledAt()
                ))
                .toList();
        if (!traces.isEmpty()) {
            toolCallTraceRepository.saveAll(traces);
            log.info(
                    "Saved {} tool call trace(s): runId={}, datasetItemId={}, resultId={}",
                    traces.size(),
                    preparedRun.runId(),
                    datasetItemId,
                    savedResult.getId()
            );
        } else {
            log.warn(
                    "Agentic result completed without tool calls: runId={}, datasetItemId={}, task={}, contextType={}, repo={}",
                    preparedRun.runId(),
                    datasetItemId,
                    request.task(),
                    request.contextType(),
                    repoFullName
            );
        }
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
