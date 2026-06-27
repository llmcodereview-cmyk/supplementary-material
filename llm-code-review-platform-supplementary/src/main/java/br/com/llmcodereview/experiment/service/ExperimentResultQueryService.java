package br.com.llmcodereview.experiment.service;

import br.com.llmcodereview.experiment.dto.response.ExperimentRunResultResponse;
import br.com.llmcodereview.experiment.domain.ExperimentRunResult;
import br.com.llmcodereview.experiment.repository.ExperimentRunResultRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class ExperimentResultQueryService {

    private final ExperimentRunResultRepository repository;
    private final ObjectMapper objectMapper;

    public List<ExperimentRunResultResponse> findResults(Integer task, Integer contextType, String modelKey, String runId, int limit) {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "id"))
                .stream()
                .filter(result -> task == null || task.equals(result.getTask()))
                .filter(result -> contextType == null || contextType.equals(result.getContextType()))
                .filter(result -> modelKey == null || modelKey.isBlank() || modelKey.equals(result.getModelKey()))
                .filter(result -> runId == null || runId.isBlank() || runId.equals(result.getRunId()))
                .sorted(Comparator
                        .comparing(ExperimentRunResult::getTask)
                        .thenComparing(ExperimentRunResult::getContextType)
                        .thenComparing(result -> parseDatasetItemId(result.getDatasetItemId()))
                        .thenComparing(ExperimentRunResult::getId))
                .limit(Math.max(1, limit))
                .map(this::toResponse)
                .toList();
    }

    private ExperimentRunResultResponse toResponse(ExperimentRunResult result) {
        JsonNode responseNode = parseJson(result.getResponseText());
        return new ExperimentRunResultResponse(
                result.getId(),
                result.getRunId(),
                result.getDatasetName(),
                result.getDatasetItemId(),
                result.getTask(),
                result.getContextType(),
                result.getBackend(),
                result.getModelName(),
                result.getModelKey(),
                result.getTemperature(),
                result.getNumCtx(),
                extractPredictedIsMerged(responseNode),
                extractPredictedLinesJson(responseNode),
                extractPredictedComment(responseNode),
                predictionSummary(result.getTask(), responseNode),
                result.getGroundTruthJson(),
                groundTruthSummary(result.getTask(), result.getGroundTruthJson()),
                result.getLatencySeconds(),
                result.getCreatedAt(),
                result.getResponseText(),
                result.getSystemPrompt(),
                result.getUserPrompt()
        );
    }

    private static final Pattern CODE_BLOCK_PATTERN = Pattern.compile("```(?:\\w+)?[ \\t]*\\n(.*?)```", Pattern.DOTALL);

    private JsonNode parseJson(String rawText) {
        if (rawText == null || rawText.isBlank()) {
            return null;
        }
        try {
            String cleanText = rawText.trim();
            Matcher matcher = CODE_BLOCK_PATTERN.matcher(cleanText);
            if (matcher.find()) {
                cleanText = matcher.group(1);
            }
            return objectMapper.readTree(cleanText);
        } catch (Exception ignored) {
            return null;
        }
    }

    private String extractPredictedIsMerged(JsonNode node) {
        JsonNode value = node == null ? null : node.get("is_merged");
        return value == null || value.isNull() ? null : value.asText();
    }

    private String extractPredictedLinesJson(JsonNode node) {
        JsonNode value = node == null ? null : node.get("lines");
        return toJsonString(value);
    }

    private String extractPredictedComment(JsonNode node) {
        JsonNode value = node == null ? null : node.get("comment");
        return value == null || value.isNull() ? null : value.asText();
    }

    private String predictionSummary(Integer task, JsonNode responseNode) {
        return switch (task) {
            case 1 -> defaultString(extractPredictedIsMerged(responseNode));
            case 2 -> defaultString(extractPredictedLinesJson(responseNode));
            case 3 -> defaultString(extractPredictedComment(responseNode));
            default -> "-";
        };
    }

    private String groundTruthSummary(Integer task, String groundTruthJson) {
        JsonNode groundTruthNode = parseJson(groundTruthJson);
        return switch (task) {
            case 1 -> {
                if (groundTruthNode == null || groundTruthNode.isNull()) {
                    yield "-";
                }
                yield groundTruthNode.asText();
            }
            case 2 -> defaultString(toJsonString(groundTruthNode));
            case 3 -> defaultString(toTask3GroundTruthString(groundTruthNode));
            default -> defaultString(groundTruthJson);
        };
    }

    private String toTask3GroundTruthString(JsonNode node) {
        if (node == null || node.isNull()) {
            return null;
        }
        if (node.isTextual()) {
            return node.asText();
        }
        if (node.isArray() && node.size() == 1 && node.get(0).isTextual()) {
            return node.get(0).asText();
        }
        return toJsonString(node);
    }

    private String toJsonString(JsonNode node) {
        if (node == null || node.isNull()) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(node);
        } catch (Exception ignored) {
            return node.toString();
        }
    }

    private String defaultString(String value) {
        return value == null || value.isBlank() ? "-" : value;
    }

    private Integer parseDatasetItemId(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ignored) {
            return Integer.MAX_VALUE;
        }
    }
}
