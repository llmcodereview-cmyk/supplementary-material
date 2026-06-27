package br.com.llmcodereview.llm;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@EnableConfigurationProperties({
        OllamaProperties.class,
        DashscopeProperties.class,
        OpenAiProviderProperties.class
})
public class LlmProviderSettingsResolver {

    private final OllamaProperties ollamaProperties;
    private final DashscopeProperties dashscopeProperties;
    private final OpenAiProviderProperties openAiProperties;

    public LlmProviderSettingsResolver(
            OllamaProperties ollamaProperties,
            DashscopeProperties dashscopeProperties,
            OpenAiProviderProperties openAiProperties
    ) {
        this.ollamaProperties = ollamaProperties;
        this.dashscopeProperties = dashscopeProperties;
        this.openAiProperties = openAiProperties;
    }

    public ProviderSettings resolve(LlmProvider provider) {
        return switch (provider) {
            case OLLAMA -> new ProviderSettings(
                    provider,
                    ollamaProperties.getBaseUrl(),
                    null,
                    ollamaProperties.getTimeoutSeconds(),
                    ollamaProperties.getMaxRetries()
            );
            case DASHSCOPE -> new ProviderSettings(
                    provider,
                    dashscopeProperties.getBaseUrl(),
                    requiredApiKey(provider, dashscopeProperties.getApiKey()),
                    dashscopeProperties.getTimeoutSeconds(),
                    dashscopeProperties.getMaxRetries()
            );
            case OPENAI -> new ProviderSettings(
                    provider,
                    openAiProperties.getBaseUrl(),
                    requiredApiKey(provider, openAiProperties.getApiKey()),
                    openAiProperties.getTimeoutSeconds(),
                    openAiProperties.getMaxRetries()
            );
        };
    }

    private String requiredApiKey(LlmProvider provider, String apiKey) {
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("Missing API key configuration for provider " + provider);
        }
        return apiKey;
    }

    public record ProviderSettings(
            LlmProvider provider,
            String baseUrl,
            String apiKey,
            long timeoutSeconds,
            int maxRetries
    ) {
    }
}
