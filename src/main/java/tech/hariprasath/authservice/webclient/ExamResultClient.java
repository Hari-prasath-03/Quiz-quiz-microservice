package tech.hariprasath.authservice.webclient;

import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import tech.hariprasath.authservice.dto.QuizResultsResponse;

import java.util.List;

@FeignClient("EXAM-SERVICE")
public interface ExamResultClient {

    @GetMapping("/get-quiz-results")
    ResponseEntity<List<QuizResultsResponse>> getQuizResult(@RequestParam("quizId") String quizId);
}
