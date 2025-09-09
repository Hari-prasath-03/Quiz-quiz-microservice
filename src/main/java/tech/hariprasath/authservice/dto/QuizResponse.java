package tech.hariprasath.authservice.dto;

import lombok.Builder;
import lombok.Data;
import tech.hariprasath.authservice.entity.QuizQuestion;

import java.util.List;

@Data
@Builder
public class QuizResponse {

    private String title;
    private List<QuizQuestion> quizQuestions;
    private String message;
}
