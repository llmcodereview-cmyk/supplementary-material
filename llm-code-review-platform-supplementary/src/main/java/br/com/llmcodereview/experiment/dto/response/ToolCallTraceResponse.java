package br.com.llmcodereview.experiment.dto.response;

import java.time.Instant;

public record ToolCallTraceResponse(
        Long id,
        String runId,
        Long experimentRunResultId,
        String datasetItemId,
        Integer task,
        Integer contextType,
        String backend,
        String repoFullName,
        String repoContextFileName,
        String repoContextPath,
        Boolean repoContextFound,
        Integer repoContextChars,
        String repoContextSha256,
        String toolName,
        String inputText,
        Integer outputChars,
        String outputSha256,
        String outputPreview,
        Long durationMillis,
        Instant calledAt
) {
}
