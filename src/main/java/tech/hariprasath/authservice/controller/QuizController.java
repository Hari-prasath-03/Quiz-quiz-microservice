package tech.hariprasath.authservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.hariprasath.authservice.annotation.UserId;
import tech.hariprasath.authservice.dto.*;
import tech.hariprasath.authservice.entity.QuizSchema;
import tech.hariprasath.authservice.service.QuizService;

import java.util.List;

@RestController
@RequestMapping("/quiz")
@RequiredArgsConstructor
public class QuizController {
    private final QuizService quizService;

    @PostMapping("/generate")
    public ResponseEntity<QuizResponse> gem(@Valid @RequestBody QuizCreationRequest request)  {
        QuizResponse quiz = quizService.createQuiz(request.getCount(), request.getTitle(), request.getLevel());
        return ResponseEntity.status(HttpStatus.CREATED).body(quiz);
    }

    @PostMapping("/save")
    public ResponseEntity<QuizResponse> saveQuiz(@Valid @RequestBody QuizSaveRequest request, @UserId String email)  {
        QuizResponse quiz = quizService.saveQuiz(request.getTitle(), request.getQuizQuestions(), email);
        return ResponseEntity.status(HttpStatus.CREATED).body(quiz);
    }

    @PutMapping("/update")
    public ResponseEntity<QuizResponse> updateQuiz(@RequestBody QuizUpdateRequest request) {
        QuizResponse quiz = quizService.updateQuiz(request.getTitle(), request.getQuestions(), request.getId());
        return ResponseEntity.status(HttpStatus.OK).body(quiz);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteQuiz(@PathVariable("id") String id) {
        quizService.deleteQuizById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/get-all")
    public ResponseEntity<List<QuizSchema>> getAllQuiz(@UserId String email) {
        List<QuizSchema> quizSchemas = quizService.getAllQuizzes(email);
        return ResponseEntity.status(HttpStatus.OK).body(quizSchemas);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<QuizSchema> getQuiz(@PathVariable("id") String id) {
        QuizSchema quizzes = quizService.getQuiz(id);
        return ResponseEntity.status(HttpStatus.OK).body(quizzes);
    }

    @GetMapping("/get-quiz-results")
    public ResponseEntity<List<QuizResultsResponse>> getQuizResult(@RequestParam("quizId") String quizId) {
        List<QuizResultsResponse> response = quizService.getAllResults(quizId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
