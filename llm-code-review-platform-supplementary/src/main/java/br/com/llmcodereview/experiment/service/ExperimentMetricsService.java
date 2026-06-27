package br.com.llmcodereview.experiment.service;

import br.com.llmcodereview.experiment.domain.ExperimentRunResult;
import br.com.llmcodereview.experiment.dto.response.TaskMetricsResponse;
import br.com.llmcodereview.experiment.repository.ExperimentRunResultRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import opennlp.tools.stemmer.PorterStemmer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExperimentMetricsService {

    private static final Pattern CODE_BLOCK_PATTERN = Pattern.compile("```(?:\\w+)?[ \\t]*\\n(.*?)```", Pattern.DOTALL);
    private static final Pattern TOKEN_PATTERN = Pattern.compile("[\\p{L}\\p{N}_]+");
    private static final double BLEU_SMOOTHING_EPSILON = 0.1d;
    private static final double[] BLEU_WEIGHTS = {0.25d, 0.25d, 0.25d, 0.25d};

    private final ExperimentRunResultRepository repository;
    private final ObjectMapper objectMapper;

    public List<TaskMetricsResponse> calculateMetrics(Integer task, String runId) {
        List<ExperimentRunResult> results = repository.findAll().stream()
                .filter(r -> task.equals(r.getTask()))
                .filter(r -> runId == null || runId.isBlank() || runId.equals(r.getRunId()))
                .toList();

        Map<String, List<ExperimentRunResult>> grouped = results.stream()
                .collect(Collectors.groupingBy(r -> r.getContextType() + "_" + r.getBackend()));

        List<TaskMetricsResponse> responses = new ArrayList<>();
        for (List<ExperimentRunResult> groupResults : grouped.values()) {
            if (groupResults.isEmpty()) {
                continue;
            }
            responses.add(switch (task) {
                case 1 -> calculateTask1(groupResults);
                case 2 -> calculateTask2(groupResults);
                case 3 -> calculateTask3(groupResults);
                default -> throw new IllegalArgumentException("Unsupported task: " + task);
            });
        }

        responses.sort((a, b) -> {
            int contextComparison = Integer.compare(a.contextType(), b.contextType());
            return contextComparison != 0 ? contextComparison : a.backend().compareTo(b.backend());
        });
        return responses;
    }

    private TaskMetricsResponse calculateTask1(List<ExperimentRunResult> results) {
        int tp = 0, fp = 0, tn = 0, fn = 0, parsed = 0;
        double latency = 0;

        for (ExperimentRunResult result : results) {
            Boolean predicted = extractIsMerged(result.getResponseText());
            Boolean truth = extractGroundTruthIsMerged(result.getGroundTruthJson());
            if (predicted != null && truth != null) {
                parsed++;
                if (predicted && truth) tp++;
                else if (predicted) fp++;
                else if (truth) fn++;
                else tn++;
            }
            latency += latency(result);
        }

        int validTotal = tp + fp + tn + fn;
        double accuracy = validTotal > 0 ? (double) (tp + tn) / validTotal : 0;
        double precision = (tp + fp) > 0 ? (double) tp / (tp + fp) : 0;
        double recall = (tp + fn) > 0 ? (double) tp / (tp + fn) : 0;
        double f1 = (precision + recall) > 0 ? 2 * precision * recall / (precision + recall) : 0;

        return response(results, parsed, tp, fp, tn, fn, accuracy, precision, recall, f1,
                null, null, null, null, null, null, null, null, null, null, null, null, latency);
    }

    private TaskMetricsResponse calculateTask2(List<ExperimentRunResult> results) {
        int parsed = 0, top1 = 0, top3 = 0, top5 = 0, top10 = 0, exact = 0;
        double reciprocalRankSum = 0;
        double latency = 0;

        for (ExperimentRunResult result : results) {
            List<String> predicted = extractLines(result.getResponseText());
            Set<String> truth = new HashSet<>(extractGroundTruthLines(result.getGroundTruthJson()));
            if (!predicted.isEmpty() && !truth.isEmpty()) {
                parsed++;
                int rank = firstRelevantRank(predicted, truth);
                if (rank == 1) top1++;
                if (rank > 0 && rank <= 3) top3++;
                if (rank > 0 && rank <= 5) top5++;
                if (rank > 0 && rank <= 10) top10++;
                if (rank > 0) {
                    reciprocalRankSum += 1.0 / rank;
                }
                if (new HashSet<>(predicted).equals(truth)) {
                    exact++;
                }
            }
            latency += latency(result);
        }

        return response(results, parsed, null, null, null, null, null, null, null, null,
                ratio(top1, parsed), ratio(top3, parsed), ratio(top5, parsed), ratio(top10, parsed),
                ratio(reciprocalRankSum, parsed), ratio(exact, parsed), null, null, null, null, null, null, latency);
    }

    private TaskMetricsResponse calculateTask3(List<ExperimentRunResult> results) {
        int parsed = 0, exact = 0;
        double bleu = 0;
        double rouge1 = 0;
        double rouge2 = 0;
        double rougeL = 0;
        double editSimilarity = 0;
        double tokenF1 = 0;
        double latency = 0;

        for (ExperimentRunResult result : results) {
            String predicted = extractComment(result.getResponseText());
            String truth = extractGroundTruthComment(result.getGroundTruthJson());
            if (predicted != null && truth != null && !truth.isBlank()) {
                parsed++;
                if (normalizeText(predicted).equals(normalizeText(truth))) {
                    exact++;
                }
                bleu += sentenceBleuLikeOriginal(predicted, truth);
                RougeScores rougeScores = rougeScores(predicted, truth);
                rouge1 += rougeScores.rouge1();
                rouge2 += rougeScores.rouge2();
                rougeL += rougeScores.rougeL();
                editSimilarity += editSimilarity(predicted, truth);
                tokenF1 += tokenF1(predicted, truth);
            }
            latency += latency(result);
        }

        return response(results, parsed, null, null, null, null, null, null, null, null,
                null, null, null, null, null, ratio(exact, parsed),
                ratio(bleu, parsed), ratio(rouge1, parsed), ratio(rouge2, parsed), ratio(rougeL, parsed),
                ratio(editSimilarity, parsed), ratio(tokenF1, parsed), latency);
    }

    private TaskMetricsResponse response(
            List<ExperimentRunResult> results,
            int parsed,
            Integer tp,
            Integer fp,
            Integer tn,
            Integer fn,
            Double accuracy,
            Double precision,
            Double recall,
            Double f1,
            Double top1,
            Double top3,
            Double top5,
            Double top10,
            Double mrr,
            Double exactMatch,
            Double avgBleu,
            Double avgRouge1,
            Double avgRouge2,
            Double avgRougeL,
            Double avgEditSimilarity,
            Double avgTokenF1,
            double totalLatency
    ) {
        ExperimentRunResult first = results.get(0);
        return new TaskMetricsResponse(
                first.getTask(),
                first.getContextType(),
                first.getBackend(),
                results.size(),
                parsed,
                results.size() - parsed,
                tp,
                fp,
                tn,
                fn,
                accuracy,
                precision,
                recall,
                f1,
                top1,
                top3,
                top5,
                top10,
                mrr,
                exactMatch,
                avgBleu,
                avgRouge1,
                avgRouge2,
                avgRougeL,
                avgEditSimilarity,
                avgTokenF1,
                ratio(totalLatency, results.size())
        );
    }

    private Boolean extractIsMerged(String text) {
        JsonNode node = parseJson(text);
        if (node == null) {
            return null;
        }
        if (node.isBoolean()) {
            return node.asBoolean();
        }
        JsonNode value = node.get("is_merged");
        return value != null && value.isBoolean() ? value.asBoolean() : null;
    }

    private Boolean extractGroundTruthIsMerged(String text) {
        JsonNode node = parseJson(text);
        return node != null && node.isBoolean() ? node.asBoolean() : extractIsMerged(text);
    }

    private List<String> extractLines(String text) {
        JsonNode node = parseJson(text);
        if (node == null) {
            return List.of();
        }
        JsonNode lines = node.has("lines") ? node.get("lines") : node;
        if (lines == null || !lines.isArray()) {
            return List.of();
        }
        List<String> values = new ArrayList<>();
        for (JsonNode line : lines) {
            if (line.isTextual()) {
                values.add(line.asText());
            }
        }
        return values;
    }

    private List<String> extractGroundTruthLines(String text) {
        JsonNode node = parseJson(text);
        if (node == null || !node.isArray()) {
            return List.of();
        }
        List<String> values = new ArrayList<>();
        for (JsonNode line : node) {
            if (line.isTextual()) {
                values.add(line.asText());
            }
        }
        return values;
    }

    private String extractComment(String text) {
        JsonNode node = parseJson(text);
        if (node == null) {
            return null;
        }
        if (node.isTextual()) {
            return node.asText();
        }
        JsonNode comment = node.get("comment");
        return comment != null && comment.isTextual() ? comment.asText() : null;
    }

    private String extractGroundTruthComment(String text) {
        JsonNode node = parseJson(text);
        if (node == null) {
            return null;
        }
        if (node.isTextual()) {
            return node.asText();
        }
        if (!node.isArray()) {
            return null;
        }
        List<String> comments = new ArrayList<>();
        for (JsonNode comment : node) {
            if (comment.isTextual()) {
                comments.add(comment.asText());
            }
        }
        return String.join("\n", comments);
    }

    private JsonNode parseJson(String text) {
        if (text == null) {
            return null;
        }
        try {
            return objectMapper.readTree(stripCodeFence(text));
        } catch (Exception ignored) {
            return null;
        }
    }

    private String stripCodeFence(String text) {
        String cleanText = text.trim();
        Matcher matcher = CODE_BLOCK_PATTERN.matcher(cleanText);
        return matcher.find() ? matcher.group(1).trim() : cleanText;
    }

    private int firstRelevantRank(List<String> predicted, Set<String> truth) {
        for (int i = 0; i < predicted.size(); i++) {
            if (truth.contains(predicted.get(i))) {
                return i + 1;
            }
        }
        return -1;
    }

    private double sentenceBleuLikeOriginal(String predicted, String truth) {
        List<String> references = whitespaceTokens(predicted);
        List<String> hypothesis = whitespaceTokens(truth);
        if (hypothesis.isEmpty()) {
            return 0;
        }

        double[] precisions = new double[BLEU_WEIGHTS.length];
        for (int n = 1; n <= BLEU_WEIGHTS.length; n++) {
            precisions[n - 1] = modifiedPrecision(references, hypothesis, n);
        }

        double logPrecisionSum = 0;
        for (int i = 0; i < BLEU_WEIGHTS.length; i++) {
            logPrecisionSum += BLEU_WEIGHTS[i] * Math.log(precisions[i]);
        }

        double brevityPenalty = brevityPenalty(references.size(), hypothesis.size());
        return brevityPenalty * Math.exp(logPrecisionSum);
    }

    private double modifiedPrecision(List<String> reference, List<String> hypothesis, int n) {
        Map<String, Integer> referenceCounts = ngramCounts(reference, n);
        Map<String, Integer> hypothesisCounts = ngramCounts(hypothesis, n);

        int overlap = 0;
        for (Map.Entry<String, Integer> entry : hypothesisCounts.entrySet()) {
            overlap += Math.min(entry.getValue(), referenceCounts.getOrDefault(entry.getKey(), 0));
        }

        int denominator = Math.max(hypothesis.size() - n + 1, 0);
        if (denominator <= 0) {
            return BLEU_SMOOTHING_EPSILON;
        }
        if (overlap == 0) {
            return BLEU_SMOOTHING_EPSILON / denominator;
        }
        return (double) overlap / denominator;
    }

    private double brevityPenalty(int referenceLength, int hypothesisLength) {
        if (hypothesisLength <= 0) {
            return 0;
        }
        if (hypothesisLength > referenceLength) {
            return 1.0;
        }
        return Math.exp(1.0 - ((double) referenceLength / hypothesisLength));
    }

    private Map<String, Integer> ngramCounts(List<String> tokens, int n) {
        Map<String, Integer> counts = new HashMap<>();
        if (tokens.size() < n) {
            return counts;
        }
        for (int i = 0; i <= tokens.size() - n; i++) {
            String key = String.join("\u0001", tokens.subList(i, i + n));
            counts.merge(key, 1, Integer::sum);
        }
        return counts;
    }

    private RougeScores rougeScores(String predicted, String truth) {
        List<String> predictedTokens = stemmedTokens(predicted);
        List<String> truthTokens = stemmedTokens(truth);
        return new RougeScores(
                rougeN(predictedTokens, truthTokens, 1),
                rougeN(predictedTokens, truthTokens, 2),
                rougeL(predictedTokens, truthTokens)
        );
    }

    private double rougeN(List<String> predictedTokens, List<String> truthTokens, int n) {
        Map<String, Integer> predictedCounts = ngramCounts(predictedTokens, n);
        Map<String, Integer> truthCounts = ngramCounts(truthTokens, n);
        if (predictedCounts.isEmpty() || truthCounts.isEmpty()) {
            return 0;
        }

        int overlap = 0;
        for (Map.Entry<String, Integer> entry : truthCounts.entrySet()) {
            overlap += Math.min(entry.getValue(), predictedCounts.getOrDefault(entry.getKey(), 0));
        }

        double precision = (double) overlap / sumCounts(truthCounts);
        double recall = (double) overlap / sumCounts(predictedCounts);
        return f1(precision, recall);
    }

    private double rougeL(List<String> predictedTokens, List<String> truthTokens) {
        if (predictedTokens.isEmpty() || truthTokens.isEmpty()) {
            return 0;
        }
        int lcs = lcsLength(predictedTokens, truthTokens);
        double precision = (double) lcs / truthTokens.size();
        double recall = (double) lcs / predictedTokens.size();
        return f1(precision, recall);
    }

    private int sumCounts(Map<String, Integer> counts) {
        return counts.values().stream().mapToInt(Integer::intValue).sum();
    }

    private int lcsLength(List<String> a, List<String> b) {
        int[][] dp = new int[a.size() + 1][b.size() + 1];
        for (int i = 1; i <= a.size(); i++) {
            for (int j = 1; j <= b.size(); j++) {
                if (a.get(i - 1).equals(b.get(j - 1))) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[a.size()][b.size()];
    }

    private double editSimilarity(String a, String b) {
        int maxLength = Math.max(a.length(), b.length());
        if (maxLength == 0) {
            return 1;
        }
        return 1.0 - ((double) levenshteinDistance(a, b) / maxLength);
    }

    private int levenshteinDistance(String a, String b) {
        int[] previous = new int[b.length() + 1];
        int[] current = new int[b.length() + 1];
        for (int j = 0; j <= b.length(); j++) {
            previous[j] = j;
        }
        for (int i = 1; i <= a.length(); i++) {
            current[0] = i;
            for (int j = 1; j <= b.length(); j++) {
                int substitutionCost = a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1;
                current[j] = Math.min(
                        Math.min(current[j - 1] + 1, previous[j] + 1),
                        previous[j - 1] + substitutionCost
                );
            }
            int[] temp = previous;
            previous = current;
            current = temp;
        }
        return previous[b.length()];
    }

    private double tokenF1(String predicted, String truth) {
        List<String> predictedTokens = tokens(predicted);
        List<String> truthTokens = tokens(truth);
        if (predictedTokens.isEmpty() || truthTokens.isEmpty()) {
            return 0;
        }

        List<String> remainingTruth = new ArrayList<>(truthTokens);
        int overlap = 0;
        for (String token : predictedTokens) {
            if (remainingTruth.remove(token)) {
                overlap++;
            }
        }

        double precision = (double) overlap / predictedTokens.size();
        double recall = (double) overlap / truthTokens.size();
        return f1(precision, recall);
    }

    private double f1(double precision, double recall) {
        return (precision + recall) > 0 ? 2 * precision * recall / (precision + recall) : 0;
    }

    private List<String> tokens(String text) {
        List<String> tokens = new ArrayList<>();
        Matcher matcher = TOKEN_PATTERN.matcher(text.toLowerCase(Locale.ROOT));
        while (matcher.find()) {
            tokens.add(matcher.group());
        }
        return tokens;
    }

    private List<String> stemmedTokens(String text) {
        PorterStemmer stemmer = new PorterStemmer();
        List<String> stemmed = new ArrayList<>();
        for (String token : tokens(text)) {
            stemmed.add(stemmer.stem(token).toString());
        }
        return stemmed;
    }

    private List<String> whitespaceTokens(String text) {
        String normalized = text == null ? "" : text.trim();
        if (normalized.isEmpty()) {
            return List.of();
        }
        return List.of(normalized.split("\\s+"));
    }

    private String normalizeText(String text) {
        return text == null ? "" : text.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
    }

    private double latency(ExperimentRunResult result) {
        return result.getLatencySeconds() == null ? 0 : result.getLatencySeconds();
    }

    private Double ratio(double numerator, int denominator) {
        return denominator > 0 ? numerator / denominator : 0;
    }

    private record RougeScores(double rouge1, double rouge2, double rougeL) {
    }
}
