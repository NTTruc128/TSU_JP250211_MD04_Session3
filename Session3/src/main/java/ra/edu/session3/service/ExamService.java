package ra.edu.session3.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.edu.session3.model.Exam;
import ra.edu.session3.model.dto.ExamDto;
import ra.edu.session3.repository.ExamRepository;
import org.springframework.data.domain.Pageable;

@Service
@Transactional

public class ExamService {

    @Autowired
    private ExamRepository examRepository;

    public Page<Exam> findAll(String search, Pageable pageable) {
        return examRepository.findAllAndSearch(search, pageable);
    }

    public Exam save(ExamDto examdto) {
        Exam exam = Exam.builder()
                .title(examdto.getTitle())
                .description(examdto.getDescription())
                .build();
        return examRepository.save(exam);
    }

    public Exam findById(Long id) {
        return examRepository.findById(id).get();
    }

}
