package tech.hariprasath.authservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import tech.hariprasath.authservice.entity.QuizSchema;

import java.util.List;

@Repository
public interface QuizRepository extends MongoRepository<QuizSchema, String> {

    List<QuizSchema> findAllByUserId(String email);
}
