package ra.edu.session3.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.edu.session3.model.Exam;
import ra.edu.session3.model.dto.ExamDto;
import ra.edu.session3.service.ExamService;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/Exam")

public class ExamController {
    @Autowired
    private ExamService examService;

    @GetMapping("/findAll")
    public String findAll(@RequestParam (name = "page", defaultValue = "0") int page,
                          @RequestParam (name = "size", defaultValue = "5") int size,
                          @RequestParam (name = "search",  required = false) String search,
                          Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Exam> examPage = examService.findAll(search, pageable);
        List<Integer> pages = new ArrayList<>();
        for (int i=0; i<examPage.getTotalPages(); i++) {
            pages.add(i);
        }

        model.addAttribute("page", page);
        model.addAttribute("size", size);
        model.addAttribute("pages", pages);
        model.addAttribute("exams", examPage.getContent());
        return "examList";

    }

    @GetMapping("/initAdd")
    public String initAdd(ExamDto examDto, Model model) {
        model.addAttribute("examDto", new ExamDto());
        return "addExam";
    }

    @PostMapping("/add")
    public String add(@Valid @ModelAttribute ExamDto examDto, BindingResult bindingResult, RedirectAttributes redirectAttributes, Model model) {
        if (bindingResult.hasErrors()) {
            return "addExam";
        }

        Exam exam = examService.save(examDto);
        if (exam != null) {
          redirectAttributes.addFlashAttribute("message", "Added successfully");
        } else {
            redirectAttributes.addFlashAttribute("message", "Failed to add exam");
        }
        return "redirect:/Exam/findAll";
    }

    @GetMapping("/findById")
    public String findExamById(Long id, Model model) {
        Exam exam = examService.findById(id);
        model.addAttribute("exam", exam);
        return "questionList";
    }
}
