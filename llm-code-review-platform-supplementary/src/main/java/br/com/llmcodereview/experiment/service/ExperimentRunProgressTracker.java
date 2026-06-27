package br.com.llmcodereview.experiment.service;

import br.com.llmcodereview.experiment.dto.response.ExperimentRunProgressResponse;
import br.com.llmcodereview.experiment.dto.request.RunExperimentRequest;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ExperimentRunProgressTracker {

    private final Map<String, ProgressState> states = new ConcurrentHashMap<>();

    public void startRun(String runId, RunExperimentRequest request, String datasetName, int totalItems) {
        ProgressState state = new ProgressState();
        state.runId = runId;
        state.status = "RUNNING";
        state.totalItems = totalItems;
        state.processedItems = 0;
        state.savedItems = 0;
        state.currentStep = "Preparando execucao";
        state.startedAt = Instant.now();
        state.datasetName = datasetName;
        state.task = request.task();
        state.contextType = request.contextType();
        state.modelName = request.modelName();
        state.modelKey = request.modelKey();
        states.put(runId, state);
    }

    public void markItemStarted(String runId, String datasetItemId, int position, int totalItems) {
        ProgressState state = requiredState(runId);
        state.currentDatasetItemId = datasetItemId;
        state.currentStep = "Processando item " + position + " de " + totalItems;
        state.totalItems = totalItems;
    }

    public void markModelCall(String runId, String datasetItemId) {
        ProgressState state = requiredState(runId);
        state.currentDatasetItemId = datasetItemId;
        state.currentStep = "Aguardando resposta do modelo para o item " + datasetItemId;
    }

    public void markItemSaved(String runId) {
        ProgressState state = requiredState(runId);
        state.processedItems += 1;
        state.savedItems += 1;
        state.currentStep = "Resultado salvo";
    }

    public void complete(String runId) {
        ProgressState state = requiredState(runId);
        state.status = "COMPLETED";
        state.currentStep = "Execucao finalizada";
        state.finishedAt = Instant.now();
        state.currentDatasetItemId = null;
    }

    public void fail(String runId, Exception exception) {
        ProgressState state = requiredState(runId);
        state.status = "FAILED";
        state.currentStep = "Execucao interrompida";
        state.errorMessage = exception.getMessage();
        state.finishedAt = Instant.now();
    }

    public ExperimentRunProgressResponse getProgress(String runId) {
        ProgressState state = requiredState(runId);
        Instant end = state.finishedAt != null ? state.finishedAt : Instant.now();
        double elapsedSeconds = Duration.between(state.startedAt, end).toMillis() / 1000.0;
        Double estimatedRemainingSeconds = null;
        if (!"COMPLETED".equals(state.status) && state.processedItems > 0 && state.totalItems > state.processedItems) {
            double avgSecondsPerItem = elapsedSeconds / state.processedItems;
            estimatedRemainingSeconds = avgSecondsPerItem * (state.totalItems - state.processedItems);
        }

        return new ExperimentRunProgressResponse(
                state.runId,
                state.status,
                state.totalItems,
                state.processedItems,
                state.savedItems,
                state.currentDatasetItemId,
                state.currentStep,
                state.errorMessage,
                state.startedAt,
                state.finishedAt,
                elapsedSeconds,
                estimatedRemainingSeconds,
                state.datasetName,
                state.task,
                state.contextType,
                state.modelName,
                state.modelKey
        );
    }

    private ProgressState requiredState(String runId) {
        ProgressState state = states.get(runId);
        if (state == null) {
            throw new IllegalArgumentException("Run not found: " + runId);
        }
        return state;
    }

    private static final class ProgressState {
        private String runId;
        private String status;
        private int totalItems;
        private int processedItems;
        private int savedItems;
        private String currentDatasetItemId;
        private String currentStep;
        private String errorMessage;
        private Instant startedAt;
        private Instant finishedAt;
        private String datasetName;
        private Integer task;
        private Integer contextType;
        private String modelName;
        private String modelKey;
    }
}