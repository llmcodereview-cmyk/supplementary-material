package br.com.llmcodereview.experiment.dto.response;

import java.time.Instant;

public record ExperimentRunProgressResponse(
        String runId,
        String status,
        int totalItems,
        int processedItems,
        int savedItems,
        String currentDatasetItemId,
        String currentStep,
        String errorMessage,
        Instant startedAt,
        Instant finishedAt,
        Double elapsedSeconds,
        Double estimatedRemainingSeconds,
        String datasetName,
        Integer task,
        Integer contextType,
        String modelName,
        String modelKey
) {
}
