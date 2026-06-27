package br.com.llmcodereview.experiment.dto.response;

public record AsyncRunExperimentResponse(
        String runId,
        String status,
        int requestedItems,
        String datasetName,
        int task,
        int contextType,
        String modelName,
        String modelKey
) {
}
