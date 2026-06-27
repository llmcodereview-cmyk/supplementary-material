package br.com.llmcodereview.experiment.prompt;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ContextCrBenchPromptBuilderTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void task2UsesPythonJsonDumpsStyleForLineMarkers() throws Exception {
        ContextCrBenchPromptBuilder builder = new ContextCrBenchPromptBuilder(objectMapper);

        PromptPair prompt = builder.build(sampleData(), 2, 1);

        assertTrue(prompt.userPrompt().contains("[\"[10][10]\", \"[][11]\"]"));
    }

    @Test
    void task3UsesPythonListReprStyleForCommentLines() throws Exception {
        ContextCrBenchPromptBuilder builder = new ContextCrBenchPromptBuilder(objectMapper);

        PromptPair prompt = builder.build(sampleData(), 3, 1);

        assertTrue(prompt.userPrompt().contains("['[10][10]', '[][11]']"));
    }

    private JsonNode sampleData() throws Exception {
        return objectMapper.readTree("""
                {
                  "id": 1,
                  "full_name": "owner/repo",
                  "lang": "java",
                  "diff_hunk": "@@ -1 +1 @@\\n-old\\n+new",
                  "diff_hunk_content_with_line_number": "[10][10] old\\n[][11] new",
                  "diff_hunk_head": "void example()",
                  "issue_title": "Issue title",
                  "issue_body": "Issue body",
                  "pr_title": "PR title",
                  "pr_body": "PR body",
                  "snippet_before": "before",
                  "snippet_after": "after",
                  "comment_lines": ["[10][10]", "[][11]"],
                  "all_line_number": ["[10][10]", "[][11]"]
                }
                """);
    }
}
