package br.com.llmcodereview.experiment.service;

import br.com.llmcodereview.experiment.config.ExperimentProperties;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RepositoryContextServiceTest {

    @TempDir
    Path tempDir;

    @Test
    void loadsNormalizesAndFingerprintsRepositoryContext() throws Exception {
        Files.writeString(
                tempDir.resolve("owner_repo.md"),
                "\uFEFFFirst line  \r\n\r\n\r\nSecond line\t\r\n",
                StandardCharsets.UTF_8
        );

        RepositoryContext context = service().findContext("owner/repo");

        assertTrue(context.found());
        assertEquals("owner_repo.md", context.fileName());
        assertEquals("First line\n\nSecond line", context.content());
        assertEquals(context.content().length(), context.contentChars());
        assertEquals(sha256(context.content()), context.contentSha256());
        assertTrue(context.path().endsWith("owner_repo.md"));
    }

    @Test
    void sanitizesRepositoryNameAndReturnsStableMissingContext() throws Exception {
        RepositoryContext context = service().findContext("owner/repo:with space");

        assertFalse(context.found());
        assertEquals("owner_repo_with_space.md", context.fileName());
        assertEquals("No repository guidelines available.", context.content());
        assertEquals(sha256(context.content()), context.contentSha256());
    }

    private RepositoryContextService service() {
        ExperimentProperties properties = new ExperimentProperties();
        properties.getRepoContexts().setDir(tempDir.toString());
        return new RepositoryContextService(properties);
    }

    private String sha256(String value) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hash = digest.digest(value.getBytes(StandardCharsets.UTF_8));
        return HexFormat.of().formatHex(hash);
    }
}
