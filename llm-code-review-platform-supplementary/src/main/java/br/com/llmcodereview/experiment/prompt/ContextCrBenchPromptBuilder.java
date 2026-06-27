package br.com.llmcodereview.experiment.prompt;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.util.StreamUtils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
public class ContextCrBenchPromptBuilder {

    private final ObjectMapper objectMapper;
    private final String task1Prefix;
    private final String task2Prefix;
    private final String task3Prefix;

    public ContextCrBenchPromptBuilder(ObjectMapper objectMapper) throws IOException {
        this.objectMapper = objectMapper;
        this.task1Prefix = readPrompt("prompts/task1_prefix.txt");
        this.task2Prefix = readPrompt("prompts/task2_prefix.txt");
        this.task3Prefix = readPrompt("prompts/task3_prefix.txt");
    }

    public PromptPair build(JsonNode data, int taskType, int contextType) {
        String systemPrompt = switch (taskType) {
            case 1 -> task1Prefix;
            case 2 -> task2Prefix;
            case 3 -> task3Prefix;
            default -> throw new IllegalArgumentException("Unsupported task type: " + taskType);
        };

        StringBuilder prompt = new StringBuilder();
        prompt.append("The full name of the repository is:\n");
        prompt.append(requiredText(data, "full_name")).append('\n');
        prompt.append("It is a repository for the following programming language:\n");
        prompt.append(requiredText(data, "lang")).append('\n');

        if (taskType == 1) {
            prompt.append("The diff hunk is:\n");
            prompt.append(requiredText(data, "diff_hunk"));
        } else {
            prompt.append("The diff hunk with line number is:\n");
            prompt.append(requiredText(data, "diff_hunk_content_with_line_number"));
        }
        prompt.append('\n');

        prompt.append("The diff hunk head is:\n");
        prompt.append(optionalText(data, "diff_hunk_head")).append('\n');

        if (taskType == 3) {
            prompt.append("You need to comment following line(s):\n");
            prompt.append(writePythonListRepr(data.get("comment_lines"))).append("\n\n");
            prompt.append("Note:\n");
            prompt.append("- Here, each line is represented in the format `[][]`. The number in the left `[]` indicates the line number in the code before the change (leave it blank if the line did not exist before), and the number in the right `[]` indicates the line number in the code after the change (leave it blank if the line was deleted after the change).\n");
        }

        if (contextType == 2 || contextType == 4 || contextType == 8) {
            prompt.append("The issue corresponding to this diff hunk is:\n");
            prompt.append("issue title is:\n");
            prompt.append(requiredText(data, "issue_title")).append('\n');
            prompt.append("issue body is:\n");
            prompt.append(optionalText(data, "issue_body")).append('\n');
        }

        if (contextType == 3 || contextType == 4 || contextType == 8) {
            prompt.append("The pull request corresponding to this diff hunk is:\n");
            prompt.append("pull request title is:\n");
            prompt.append(requiredText(data, "pr_title")).append('\n');
            prompt.append("pull request body is:\n");
            prompt.append(optionalText(data, "pr_body")).append('\n');
        }

        if (contextType == 5 || contextType == 7 || contextType == 8) {
            prompt.append("The code context before the modification (the complete function/class or neighboring code containing the diff hunk) is:\n");
            prompt.append(requiredText(data, "snippet_before")).append('\n');
        }

        if (contextType == 6 || contextType == 7 || contextType == 8) {
            prompt.append("The code context after the modification (the complete function/class or neighboring code containing the diff hunk) is:\n");
            prompt.append(requiredText(data, "snippet_after")).append('\n');
        }

        if (contextType == 5 || contextType == 6 || contextType == 7 || contextType == 8) {
            prompt.append("Note:\n");
            prompt.append("- The \"context\" refers to the complete function, class, or neighboring code where the diff hunk is located, both before and after the modification.\n");
        }

        if (taskType == 2) {
            prompt.append("The elements in the \"lines\" array can only be selected from the line markers below. No other formats or line markers are allowed; otherwise, they will not match.\n");
            prompt.append(writePythonJson(data.get("all_line_number"))).append('\n');
        }

        prompt.append("Note: Only output the JSON result. Do not output any other text, explanation, or formatting!");
        return new PromptPair(systemPrompt, prompt.toString());
    }

    private String readPrompt(String classpathLocation) throws IOException {
        ClassPathResource resource = new ClassPathResource(classpathLocation);
        return StreamUtils.copyToString(resource.getInputStream(), StandardCharsets.UTF_8);
    }

    private String requiredText(JsonNode data, String fieldName) {
        JsonNode value = data.get(fieldName);
        if (value == null || value.isNull()) {
            throw new IllegalArgumentException("Missing required dataset field: " + fieldName);
        }
        return value.asText();
    }

    private String optionalText(JsonNode data, String fieldName) {
        JsonNode value = data.get(fieldName);
        return value == null || value.isNull() ? "" : value.asText();
    }

    private String writePythonListRepr(JsonNode node) {
        if (node == null || !node.isArray()) {
            return String.valueOf(node);
        }
        StringBuilder result = new StringBuilder("[");
        for (int i = 0; i < node.size(); i++) {
            if (i > 0) {
                result.append(", ");
            }
            result.append('\'').append(node.get(i).asText().replace("\\", "\\\\").replace("'", "\\'")).append('\'');
        }
        return result.append(']').toString();
    }

    private String writePythonJson(JsonNode node) {
        if (node != null && node.isArray()) {
            StringBuilder result = new StringBuilder("[");
            for (int i = 0; i < node.size(); i++) {
                if (i > 0) {
                    result.append(", ");
                }
                result.append(writePythonJson(node.get(i)));
            }
            return result.append(']').toString();
        }
        if (node != null && node.isObject()) {
            StringBuilder result = new StringBuilder("{");
            boolean first = true;
            for (var field : node.properties()) {
                if (!first) {
                    result.append(", ");
                }
                result.append(writePythonJson(objectMapper.valueToTree(field.getKey())));
                result.append(": ");
                result.append(writePythonJson(field.getValue()));
                first = false;
            }
            return result.append('}').toString();
        }
        try {
            return objectMapper.writeValueAsString(node);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Could not serialize JSON node", e);
        }
    }
}
