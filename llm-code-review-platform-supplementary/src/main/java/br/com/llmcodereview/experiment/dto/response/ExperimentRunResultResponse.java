package br.com.llmcodereview.experiment.dto.response;

import java.time.Instant;

public record ExperimentRunResultResponse(
        Long id,
        String runId,
        String datasetName,
        String datasetItemId,
        Integer task,
        Integer contextType,
        String backend,
        String modelName,
        String modelKey,
        Double temperature,
        Integer numCtx,
        String predictedIsMerged,
        String predictedLinesJson,
        String predictedComment,
        String predictionSummary,
        String groundTruthJson,
        String groundTruthSummary,
        Double latencySeconds,
        Instant createdAt,
        String responseText,
        String systemPrompt,
        String userPrompt
) {
}
