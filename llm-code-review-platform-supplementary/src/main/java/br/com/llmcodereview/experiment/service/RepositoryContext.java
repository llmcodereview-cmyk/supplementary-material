package br.com.llmcodereview.experiment.service;

public record RepositoryContext(
        String repoFullName,
        String fileName,
        String path,
        boolean found,
        String content,
        int contentChars,
        String contentSha256
) {
}
