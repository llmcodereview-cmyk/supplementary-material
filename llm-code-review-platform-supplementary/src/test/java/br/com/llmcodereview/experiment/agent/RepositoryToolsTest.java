package br.com.llmcodereview.experiment.agent;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RepositoryToolsTest {

    @Test
    void tracesGuidelineReads() throws Exception {
        RepositoryTools tools = new RepositoryTools("Architecture guideline\nUse service layer.");

        String output = tools.readRepositoryGuidelines();

        List<RepositoryToolCall> calls = tools.toolCalls();
        assertEquals("Architecture guideline\nUse service layer.", output);
        assertEquals(1, calls.size());
        assertEquals("readRepositoryGuidelines", calls.get(0).toolName());
        assertEquals(output.length(), calls.get(0).outputChars());
        assertEquals(sha256(output), calls.get(0).outputSha256());
        assertEquals(output, calls.get(0).outputPreview());
        assertNotNull(calls.get(0).calledAt());
    }

    @Test
    void tracesSearchesAndLimitsLongPreviews() {
        String longLine = "needle " + "x".repeat(2500);
        RepositoryTools tools = new RepositoryTools(longLine);

        String output = tools.searchRepositoryGuidelines("needle");

        RepositoryToolCall call = tools.toolCalls().get(0);
        assertEquals("searchRepositoryGuidelines", call.toolName());
        assertEquals("needle", call.input());
        assertEquals(output.length(), call.outputChars());
        assertEquals(2000, call.outputPreview().length());
        assertTrue(output.contains("needle"));
    }

    @Test
    void buildsReviewBriefWithRelevantSections() {
        RepositoryTools tools = new RepositoryTools("""
                # Testing
                - Run unit tests before merge
                - Add regression coverage for bug fixes

                # Naming
                - Prefer explicit names for public APIs

                # Performance
                - Avoid unnecessary allocations in hot paths
                """);

        String output = tools.prepareRepositoryReviewBrief("merge tests regression");

        RepositoryToolCall call = tools.toolCalls().get(0);
        assertEquals("prepareRepositoryReviewBrief", call.toolName());
        assertEquals("merge tests regression", call.input());
        assertTrue(output.contains("Testing"));
        assertTrue(output.contains("regression"));
    }

    private String sha256(String value) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hash = digest.digest(value.getBytes(StandardCharsets.UTF_8));
        return HexFormat.of().formatHex(hash);
    }
}
