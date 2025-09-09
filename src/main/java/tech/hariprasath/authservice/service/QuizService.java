package tech.hariprasath.authservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.hariprasath.authservice.customexception.QuizNotFoundException;
import tech.hariprasath.authservice.dto.QuizResponse;
import tech.hariprasath.authservice.dto.QuizResultsResponse;
import tech.hariprasath.authservice.entity.QuizQuestion;
import tech.hariprasath.authservice.entity.QuizSchema;
import tech.hariprasath.authservice.repository.QuizRepository;
import tech.hariprasath.authservice.utils.Gemini;
import tech.hariprasath.authservice.webclient.ExamResultClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuizService {
    private final Gemini gemini;
    private final QuizRepository quizRepository;
    private final ExamResultClient resultClient;

    public QuizResponse createQuiz(int noOfQuestions, String title, String level)  {
        List<QuizQuestion> questions = gemini.createQuiz(noOfQuestions, title, level);
        return convertToQuizResponse(questions, title, "Quiz in the topic " +title+ " is created");
    }

    public QuizResponse saveQuiz(String title, List<QuizQuestion> questions, String email) {
        QuizSchema newQuizSchema = QuizSchema.builder().title(title).questions(questions).userId(email).build();
        quizRepository.save(newQuizSchema);
        return convertToQuizResponse(questions, title, "Quiz have been saved successfully");
    }

    public QuizResponse updateQuiz(String title, List<QuizQuestion> quizQuestions, String id) {
        QuizSchema existingQuizSchema = quizRepository.findById(id).orElseThrow(() -> new QuizNotFoundException("Quiz not found"));
        existingQuizSchema.setTitle(title);
        existingQuizSchema.setQuestions(quizQuestions);
        quizRepository.save(existingQuizSchema);
        return convertToQuizResponse(quizQuestions, title, "Quiz have been updated successfully");
    }

   public List<QuizSchema> getAllQuizzes(String email) {
        return quizRepository.findAllByUserId(email);
    }

    public QuizSchema getQuiz(String id) {
        return quizRepository.findById(id)
                .orElseThrow(() -> new QuizNotFoundException("Quiz not found"));
    }

    public void deleteQuizById(String id) {
        quizRepository.deleteById(id);
    }

    private QuizResponse convertToQuizResponse(List<QuizQuestion> questions, String title, String message) {
        return QuizResponse.builder()
                .title(title)
                .quizQuestions(questions)
                .message(message)
                .build();
    }

    public List<QuizResultsResponse> getAllResults(String quizId) {
        return resultClient.getQuizResult(quizId).getBody();
    }
}
