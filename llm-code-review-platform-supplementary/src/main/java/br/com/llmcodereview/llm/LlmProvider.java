package br.com.llmcodereview.llm;

import java.util.Locale;

public enum LlmProvider {
    OLLAMA,
    DASHSCOPE,
    OPENAI;

    public static LlmProvider fromRequest(String rawValue) {
        if (rawValue == null || rawValue.isBlank()) {
            return OLLAMA;
        }

        return switch (rawValue.trim().toLowerCase(Locale.ROOT)) {
            case "ollama" -> OLLAMA;
            case "dashscope", "qwen", "qwen-cloud", "qwencloud" -> DASHSCOPE;
            case "openai", "chatgpt" -> OPENAI;
            default -> throw new IllegalArgumentException("Unsupported LLM provider: " + rawValue);
        };
    }
}
