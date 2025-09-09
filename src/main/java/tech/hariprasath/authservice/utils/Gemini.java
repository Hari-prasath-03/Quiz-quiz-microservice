package tech.hariprasath.authservice.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tech.hariprasath.authservice.dto.GeminiRequestPayload;
import tech.hariprasath.authservice.entity.QuizQuestion;
import tech.hariprasath.authservice.webclient.GeminiClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class Gemini {
    private final GeminiClient geminiClient;
    private final ObjectMapper objectMapper;

    public List<QuizQuestion> createQuiz(int noOfQuestions, String title, String level) {
        String prompt = String.format("""
            Generate a quiz with %d multiple-choice questions on the topic "%s" in %s level.

            Return the result as a JSON array in the following format:
            [
              {
                "id": 1,
                "question": "Sample question?",
                "options": {
                  "a": "Option A",
                  "b": "Option B",
                  "c": "Option C",
                  "d": "Option D"
                },
                "correctOption": "a"
              }
            ]

            Only return the JSON array. The questions should be clear and relevant to the topic.
            Each question must have exactly four options labeled 'a' through 'd', and only one correct answer.
            """, noOfQuestions, title, level);

        GeminiRequestPayload payload = new GeminiRequestPayload(prompt);
        String response = geminiClient.generateQuiz(payload);

        return extractContent(response, new TypeReference<List<QuizQuestion>>() {});
    }

    private <T> T extractContent(String response, TypeReference<T> typeReference) {
        try {
            JsonNode root = objectMapper.readTree(response);
            String rawText = root
                    .path("candidates").get(0)
                    .path("content").path("parts").get(0)
                    .path("text").asText();

            String cleanedJson = rawText
                    .replaceAll("^```json\\s*", "")
                    .replaceAll("```$", "")
                    .trim();

            return objectMapper.readValue(cleanedJson, typeReference);

        } catch (Exception ex) {
            ex.printStackTrace(System.err);
            return null;
        }
    }
}
