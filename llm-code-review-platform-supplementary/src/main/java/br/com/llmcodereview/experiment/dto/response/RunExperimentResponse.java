package br.com.llmcodereview.experiment.dto.response;

public record RunExperimentResponse(
        int saved,
        String runId,
        String datasetName,
        int task,
        int contextType,
        String modelName,
        String modelKey
) {
}
