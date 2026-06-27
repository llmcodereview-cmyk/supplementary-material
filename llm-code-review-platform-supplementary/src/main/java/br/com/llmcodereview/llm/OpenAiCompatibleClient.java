package br.com.llmcodereview.llm;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class OpenAiCompatibleClient {

    private static final Logger log = LoggerFactory.getLogger(OpenAiCompatibleClient.class);

    @SuppressWarnings("unchecked")
    public String chat(
            LlmProviderSettingsResolver.ProviderSettings settings,
            String model,
            String systemPrompt,
            String userPrompt,
            double temperature,
            Integer numCtx
    ) {
        log.info(
                "Calling OpenAI-compatible chat: provider={}, baseUrl={}, model={}, temperature={}, numCtx={}, systemPromptChars={}, userPromptChars={}",
                settings.provider(),
                settings.baseUrl(),
                model,
                temperature,
                numCtx,
                systemPrompt.length(),
                userPrompt.length()
        );

        if (numCtx != null && numCtx > 0) {
            log.info("Ignoring numCtx for provider {} because it is Ollama-specific", settings.provider());
        }

        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(Map.of("role", "system", "content", systemPrompt));
        messages.add(Map.of("role", "user", "content", userPrompt));

        Map<String, Object> request = new LinkedHashMap<>();
        request.put("model", model);
        request.put("messages", messages);
        request.put("temperature", temperature);
        request.put("stream", false);

        Map<String, Object> response = RestClient.builder()
                .baseUrl(settings.baseUrl())
                .defaultHeader("Authorization", "Bearer " + settings.apiKey())
                .build()
                .post()
                .uri("/chat/completions")
                .body(request)
                .retrieve()
                .body(Map.class);

        if (response == null || !(response.get("choices") instanceof List<?> choices) || choices.isEmpty()) {
            throw new IllegalStateException("OpenAI-compatible response did not include choices");
        }

        Object firstChoice = choices.get(0);
        if (!(firstChoice instanceof Map<?, ?> choice)) {
            throw new IllegalStateException("OpenAI-compatible response choice is not an object");
        }

        Object messageObject = choice.get("message");
        if (!(messageObject instanceof Map<?, ?> message)) {
            throw new IllegalStateException("OpenAI-compatible response did not include message");
        }

        Object content = message.get("content");
        if (!(content instanceof String text)) {
            throw new IllegalStateException("OpenAI-compatible response did not include message.content");
        }

        return text;
    }
}
