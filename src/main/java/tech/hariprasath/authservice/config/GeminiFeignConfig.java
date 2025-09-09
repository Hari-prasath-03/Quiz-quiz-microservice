package tech.hariprasath.authservice.config;

import feign.RequestInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Just to inject header for the gemini request

@Configuration
public class GeminiFeignConfig {

    @Value("${gemini.api.key}")
    private String geminiApiKey;

    @Bean
    public RequestInterceptor geminiHandlerInterceptor() {
        return template -> {
            template.header("Content-Type", "application/json");
            template.header("X-goog-api-key", geminiApiKey);
        };
    }
}
