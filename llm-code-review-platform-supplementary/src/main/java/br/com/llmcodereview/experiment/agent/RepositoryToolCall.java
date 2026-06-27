package br.com.llmcodereview.experiment.agent;

import java.time.Instant;

public record RepositoryToolCall(
        String toolName,
        String input,
        String outputPreview,
        int outputChars,
        String outputSha256,
        long durationMillis,
        Instant calledAt
) {
}
