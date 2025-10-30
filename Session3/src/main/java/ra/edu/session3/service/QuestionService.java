package ra.edu.session3.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.session3.model.Exam;
import ra.edu.session3.model.Question;
import ra.edu.session3.model.dto.QuestionDto;
import ra.edu.session3.repository.QuestionRepository;

import java.util.List;

@Service

public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private ExamService examService;

    public List<Question> findByExamId(Long examId) {
        return questionRepository.findByExamId(examId);
    }

    public Question save(QuestionDto questionDto, Long id) {
        Exam exam = examService.findById(id);

        Question question = Question.builder()
                .content(questionDto.getContent())
                .exam(exam)
                .build();
        return questionRepository.save(question);
    }

    public Question findById(Long questionId) {
        return questionRepository.findById(questionId).orElse(null);
    }
}
