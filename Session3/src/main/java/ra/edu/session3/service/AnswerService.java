package ra.edu.session3.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.edu.session3.model.Answer;
import ra.edu.session3.model.Question;
import ra.edu.session3.model.dto.AnswerDto;
import ra.edu.session3.repository.AnswerRepository;

import java.util.List;

@Service
@Transactional

public class AnswerService {
    @Autowired
    private AnswerRepository answerRepository;
    @Autowired
    private QuestionService questionService;

    public List<Answer> findByQuestionId(@Param("id") Long id){
        return answerRepository.findByQuestionId(id);
    }

    public Answer save(AnswerDto answerDto, Long questionId) {
       Question question = questionService.findById(questionId);

        Answer answer = Answer.builder()
                .content(answerDto.getContent())
                .isCorrect(answerDto.getIsCorrect())
                .question(question)
                .build();
        return answerRepository.save(answer);
    }

    public Answer findById(Long id){
        return answerRepository.findById(id).orElse(null);
    }
}
