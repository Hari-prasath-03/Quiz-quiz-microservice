package tech.hariprasath.authservice.webclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import tech.hariprasath.authservice.config.GeminiFeignConfig;
import tech.hariprasath.authservice.dto.GeminiRequestPayload;

@FeignClient(
        name = "geminiClient",
        url = "${gemini.api.url}",
        configuration = GeminiFeignConfig.class
)
public interface GeminiClient {

    @PostMapping
    String generateQuiz(@RequestBody GeminiRequestPayload payload);
}
