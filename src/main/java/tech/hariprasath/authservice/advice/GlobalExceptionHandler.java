package tech.hariprasath.authservice.advice;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tech.hariprasath.authservice.customexception.QuizNotFoundException;

import java.util.Map;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {
    private final ObjectMapper objectMapper;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleException(MethodArgumentNotValidException ex) {
        ProblemDetail errorResponse = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        errorResponse.setProperty("message", ex.getBindingResult().getFieldErrors().stream().findFirst().map(DefaultMessageSourceResolvable::getDefaultMessage).orElse("Validation error"));
        errorResponse.setProperty("success", false);
        return errorResponse;
    }

    @ExceptionHandler(QuizNotFoundException.class)
    public ProblemDetail handleException(QuizNotFoundException ex) {
        ProblemDetail errorResponse = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
        errorResponse.setProperty("message", ex.getMessage());
        errorResponse.setProperty("success", false);
        return errorResponse;
    }

    @ExceptionHandler(MissingRequestHeaderException.class)
    public ProblemDetail handleException(MissingRequestHeaderException ex) {
        ProblemDetail errorResponse = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        errorResponse.setProperty("message", ex.getMessage());
        errorResponse.setProperty("success", false);
        return errorResponse;
    }

    @ExceptionHandler(FeignException.class)
    public ProblemDetail handleFeignException(FeignException ex) throws JsonProcessingException {
        ProblemDetail errorResponse = ProblemDetail.forStatus(ex.status());
        String jsonBody = ex.contentUTF8();
        Map messages = objectMapper.readValue(jsonBody, Map.class);
        errorResponse.setProperty("success", false);
        errorResponse.setProperty("message", messages.get("message"));
        return errorResponse;
    }

    @ExceptionHandler(FeignException.ServiceUnavailable.class)
    public ProblemDetail handleFeignException(FeignException.ServiceUnavailable ex) {
        ProblemDetail errorResponse = ProblemDetail.forStatus(ex.status());
        errorResponse.setProperty("success", false);
        errorResponse.setProperty("message", ex.getMessage());
        return errorResponse;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleException(Exception ex) {
        ProblemDetail errorResponse = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        errorResponse.setProperty("success", false);
        errorResponse.setProperty("message", ex.getMessage());
        return errorResponse;
    }
}
