package ra.edu.session3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ra.edu.session3.model.Answer;

import java.util.List;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
    @Query ("select a from Answer a where a.question.id = :id")
    List<Answer> findByQuestionId(@Param("id") Long id);
}
