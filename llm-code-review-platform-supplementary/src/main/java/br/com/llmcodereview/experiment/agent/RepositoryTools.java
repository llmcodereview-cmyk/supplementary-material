package br.com.llmcodereview.experiment.agent;

import dev.langchain4j.agent.tool.Tool;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RepositoryTools {

    private static final int MAX_CONTEXT_CHARS = 8_000;
    private static final int CONTEXT_WINDOW_LINES = 3;
    private static final int MAX_SEARCH_RESULT_CHARS = 6_000;
    private static final int MAX_BRIEF_CHARS = 4_500;
    private static final int MAX_BRIEF_SECTIONS = 3;
    private static final int MAX_BRIEF_LINES_PER_SECTION = 4;
    private static final int OUTPUT_PREVIEW_LIMIT = 2_000;
    private static final Pattern TOKEN_PATTERN = Pattern.compile("[A-Za-z][A-Za-z0-9_\\-]{2,}");
    private static final Set<String> STOPWORDS = Set.of(
            "the", "and", "for", "with", "that", "this", "from", "into", "when", "where",
            "have", "has", "was", "were", "will", "would", "should", "could", "about",
            "after", "before", "only", "then", "than", "line", "lines", "code", "diff",
            "pull", "request", "issue", "task", "json", "repo", "repository", "comment"
    );

    private final String repoContext;
    private final List<RepositoryToolCall> toolCalls = new ArrayList<>();

    public RepositoryTools(String repoContext) {
        this.repoContext = repoContext != null ? repoContext : "";
    }

    @Tool("Reads the architectural guidelines and context for the repository. If the context is too large, a summary with the first sections will be returned. Use searchRepositoryGuidelines for specific topics.")
    public String readRepositoryGuidelines() {
        return trace("readRepositoryGuidelines", null, () -> {
            if (repoContext.length() <= MAX_CONTEXT_CHARS) {
                return repoContext;
            }
            String truncated = repoContext.substring(0, MAX_CONTEXT_CHARS);
            int lastNewLine = truncated.lastIndexOf('\n');
            if (lastNewLine > 0) {
                truncated = truncated.substring(0, lastNewLine);
            }
            return truncated
                    + "\n\n--- TRUNCATED (total: " + repoContext.length() + " chars) ---"
                    + "\nThe repository context is too large to read completely."
                    + "\nUse searchRepositoryGuidelines with focused keywords if you need details.";
        });
    }

    @Tool("Prepares a compact repository review brief focused on the current code review task. Use this first when you want the most relevant repository rules without reading the full document.")
    public String prepareRepositoryReviewBrief(String focus) {
        return trace("prepareRepositoryReviewBrief", focus, () -> buildReviewBrief(focus));
    }

    @Tool("Searches the repository guidelines for a specific keyword or phrase and returns matching lines with surrounding context. Use this to find specific rules about testing, merging, contributions, architecture, or naming.")
    public String searchRepositoryGuidelines(String keyword) {
        return trace("searchRepositoryGuidelines", keyword, () -> {
            if (keyword == null || keyword.isBlank()) {
                return "Keyword is empty.";
            }

            List<String> terms = tokenize(keyword);
            if (terms.isEmpty()) {
                return "Keyword is empty.";
            }

            String[] lines = repoContext.split("\\r?\\n");
            List<ScoredLine> rankedMatches = new ArrayList<>();
            String lowerKeyword = keyword.toLowerCase(Locale.ROOT);

            for (int i = 0; i < lines.length; i++) {
                String lowerLine = lines[i].toLowerCase(Locale.ROOT);
                int score = 0;
                if (lowerLine.contains(lowerKeyword)) {
                    score += 4;
                }
                for (String term : terms) {
                    if (lowerLine.contains(term)) {
                        score += 2;
                    }
                }
                if (score > 0) {
                    rankedMatches.add(new ScoredLine(i, score));
                }
            }

            if (rankedMatches.isEmpty()) {
                return "No matches found for keyword: " + keyword;
            }

            rankedMatches.sort(Comparator.comparingInt(ScoredLine::score).reversed().thenComparingInt(ScoredLine::index));
            Set<Integer> matchingIndices = new LinkedHashSet<>();
            for (ScoredLine match : rankedMatches) {
                matchingIndices.add(match.index());
                if (matchingIndices.size() >= 5) {
                    break;
                }
            }

            Set<Integer> expandedIndices = new LinkedHashSet<>();
            for (int idx : matchingIndices) {
                for (int j = Math.max(0, idx - CONTEXT_WINDOW_LINES);
                     j <= Math.min(lines.length - 1, idx + CONTEXT_WINDOW_LINES);
                     j++) {
                    expandedIndices.add(j);
                }
            }

            StringBuilder result = new StringBuilder();
            int prevIdx = -2;
            for (int idx : expandedIndices) {
                if (idx > prevIdx + 1 && prevIdx >= 0) {
                    result.append("  ...\n");
                }
                if (matchingIndices.contains(idx)) {
                    result.append(">>> ").append(lines[idx]).append("\n");
                } else {
                    result.append("    ").append(lines[idx]).append("\n");
                }
                prevIdx = idx;
            }

            String output = result.toString();
            if (output.length() > MAX_SEARCH_RESULT_CHARS) {
                output = output.substring(0, MAX_SEARCH_RESULT_CHARS)
                        + "\n--- TRUNCATED (too many matches) ---";
            }

            return "[" + matchingIndices.size() + " top match(es) for '" + keyword + "']\n" + output;
        });
    }

    public List<RepositoryToolCall> toolCalls() {
        return List.copyOf(toolCalls);
    }

    private String buildReviewBrief(String focus) {
        if (repoContext.isBlank()) {
            return "No repository guidelines available.";
        }

        List<String> terms = tokenize(focus);
        List<Section> sections = splitSections(repoContext);
        List<RankedSection> rankedSections = new ArrayList<>();

        for (Section section : sections) {
            int score = scoreSection(section, terms);
            rankedSections.add(new RankedSection(section, score));
        }

        rankedSections.sort(Comparator.comparingInt(RankedSection::score).reversed());
        List<RankedSection> selected = rankedSections.stream()
                .filter(section -> section.score() > 0)
                .limit(MAX_BRIEF_SECTIONS)
                .toList();
        if (selected.isEmpty()) {
            selected = rankedSections.stream().limit(Math.min(MAX_BRIEF_SECTIONS, rankedSections.size())).toList();
        }

        StringBuilder result = new StringBuilder();
        result.append("Repository review brief");
        if (focus != null && !focus.isBlank()) {
            result.append(" for focus: ").append(focus);
        }
        result.append("\n");

        for (RankedSection rankedSection : selected) {
            Section section = rankedSection.section();
            result.append("\n## ").append(section.heading()).append("\n");
            List<String> informativeLines = selectInformativeLines(section.lines(), terms);
            if (informativeLines.isEmpty()) {
                informativeLines = section.lines().stream()
                        .filter(line -> !line.isBlank())
                        .limit(MAX_BRIEF_LINES_PER_SECTION)
                        .toList();
            }
            for (String line : informativeLines) {
                result.append("- ").append(line.trim()).append("\n");
            }
        }

        String output = result.toString().trim();
        if (output.length() > MAX_BRIEF_CHARS) {
            return output.substring(0, MAX_BRIEF_CHARS) + "\n--- TRUNCATED REVIEW BRIEF ---";
        }
        return output;
    }

    private List<Section> splitSections(String content) {
        String[] lines = content.split("\\r?\\n");
        List<Section> sections = new ArrayList<>();
        String currentHeading = "General guidelines";
        List<String> currentLines = new ArrayList<>();

        for (String rawLine : lines) {
            String line = rawLine.strip();
            if (isHeading(line)) {
                if (!currentLines.isEmpty()) {
                    sections.add(new Section(currentHeading, List.copyOf(currentLines)));
                    currentLines = new ArrayList<>();
                }
                currentHeading = line.replaceFirst("^#+\\s*", "").trim();
                continue;
            }
            currentLines.add(rawLine);
        }
        if (!currentLines.isEmpty()) {
            sections.add(new Section(currentHeading, List.copyOf(currentLines)));
        }
        if (sections.isEmpty()) {
            sections.add(new Section("General guidelines", List.of(content)));
        }
        return sections;
    }

    private boolean isHeading(String line) {
        return line.startsWith("#") || (line.endsWith(":") && line.length() < 80);
    }

    private int scoreSection(Section section, List<String> terms) {
        String heading = section.heading().toLowerCase(Locale.ROOT);
        int score = 0;
        for (String term : terms) {
            if (heading.contains(term)) {
                score += 4;
            }
        }
        for (String line : section.lines()) {
            String lowerLine = line.toLowerCase(Locale.ROOT);
            for (String term : terms) {
                if (lowerLine.contains(term)) {
                    score += 1;
                }
            }
        }
        return score;
    }

    private List<String> selectInformativeLines(List<String> lines, List<String> terms) {
        List<RankedLine> ranked = new ArrayList<>();
        for (String line : lines) {
            String trimmed = line.trim();
            if (trimmed.isBlank()) {
                continue;
            }
            String lower = trimmed.toLowerCase(Locale.ROOT);
            int score = 0;
            for (String term : terms) {
                if (lower.contains(term)) {
                    score += 2;
                }
            }
            if (trimmed.startsWith("-") || trimmed.startsWith("*") || trimmed.matches("\\d+\\..*")) {
                score += 1;
            }
            if (score > 0) {
                ranked.add(new RankedLine(trimmed, score));
            }
        }

        ranked.sort(Comparator.comparingInt(RankedLine::score).reversed());
        return ranked.stream()
                .map(RankedLine::line)
                .distinct()
                .limit(MAX_BRIEF_LINES_PER_SECTION)
                .toList();
    }

    private List<String> tokenize(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }
        List<String> tokens = new ArrayList<>();
        Matcher matcher = TOKEN_PATTERN.matcher(text.toLowerCase(Locale.ROOT));
        while (matcher.find()) {
            String token = matcher.group();
            if (!STOPWORDS.contains(token)) {
                tokens.add(token);
            }
        }
        return tokens.stream().distinct().limit(12).toList();
    }

    private String trace(String toolName, String input, ToolOperation operation) {
        Instant calledAt = Instant.now();
        String output = operation.run();
        long durationMillis = Duration.between(calledAt, Instant.now()).toMillis();
        toolCalls.add(new RepositoryToolCall(
                toolName,
                input,
                preview(output),
                output.length(),
                sha256(output),
                durationMillis,
                calledAt
        ));
        return output;
    }

    private String preview(String output) {
        if (output.length() <= OUTPUT_PREVIEW_LIMIT) {
            return output;
        }
        return output.substring(0, OUTPUT_PREVIEW_LIMIT);
    }

    private String sha256(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(value.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is not available", e);
        }
    }

    @FunctionalInterface
    private interface ToolOperation {
        String run();
    }

    private record ScoredLine(int index, int score) {
    }

    private record RankedLine(String line, int score) {
    }

    private record Section(String heading, List<String> lines) {
    }

    private record RankedSection(Section section, int score) {
    }
}
