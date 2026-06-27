package br.com.llmcodereview.llm;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
@EnableConfigurationProperties(OllamaProperties.class)
public class OllamaClient {

    private static final Logger log = LoggerFactory.getLogger(OllamaClient.class);

    private final RestClient restClient;
    private final String baseUrl;

    public OllamaClient(OllamaProperties properties) {
        this.baseUrl = properties.getBaseUrl();
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    @SuppressWarnings("unchecked")
    public String chat(String model, String systemPrompt, String userPrompt, double temperature, Integer numCtx) {
        log.info(
                "Calling Ollama chat: baseUrl={}, model={}, temperature={}, numCtx={}, systemPromptChars={}, userPromptChars={}",
                baseUrl,
                model,
                temperature,
                numCtx,
                systemPrompt.length(),
                userPrompt.length()
        );

        Map<String, Object> options = new LinkedHashMap<>();
        options.put("temperature", temperature);
        if (numCtx != null && numCtx > 0) {
            options.put("num_ctx", numCtx);
        }

        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(Map.of("role", "system", "content", systemPrompt));
        messages.add(Map.of("role", "user", "content", userPrompt));

        Map<String, Object> request = new LinkedHashMap<>();
        request.put("model", model);
        request.put("messages", messages);
        request.put("stream", false);
        request.put("options", options);

        Map<String, Object> response = restClient.post()
                .uri("/api/chat")
                .body(request)
                .retrieve()
                .body(Map.class);

        if (response == null || !(response.get("message") instanceof Map<?, ?> message)) {
            throw new IllegalStateException("Ollama response did not include a message object");
        }
        Object content = message.get("content");
        if (!(content instanceof String text)) {
            throw new IllegalStateException("Ollama response did not include message.content");
        }
        return text;
    }
}
