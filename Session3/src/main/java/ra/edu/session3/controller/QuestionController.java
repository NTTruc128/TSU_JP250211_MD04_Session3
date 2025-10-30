package ra.edu.session3.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.edu.session3.model.Exam;
import ra.edu.session3.model.Question;
import ra.edu.session3.model.dto.QuestionDto;
import ra.edu.session3.service.ExamService;
import ra.edu.session3.service.QuestionService;

import java.util.List;

@Controller
@RequestMapping("/Question")
public class QuestionController {
    @Autowired
    private QuestionService questionService;

    @Autowired
    private ExamService examService;

    @GetMapping("/findAll")
    public String findAll(@RequestParam("id") Long id, Model model) {
        Exam exam = examService.findById(id);
        model.addAttribute("exam", exam);

        List<Question> questions = questionService.findByExamId(id);
        model.addAttribute("questions", questions);
        return "questionList";
    }

    @GetMapping("/initAdd")
    public String initAdd(@RequestParam("id") Long id, Model model) {
        Exam exam = examService.findById(id);
        model.addAttribute("exam", exam);

        QuestionDto questionDto = new QuestionDto();
        model.addAttribute("questionDto", questionDto);
        return "addQuestion";
    }

    @PostMapping("/addQuestion")
    public String saveQuestion(@RequestParam("id") Long id,
                               @Valid @ModelAttribute QuestionDto questionDto,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("questionDto", questionDto);
            return "addQuestion";
        }

        Question question = questionService.save(questionDto, id);
        if (question != null) {
           redirectAttributes.addFlashAttribute("message", "Question added successfully");
        } else {
            redirectAttributes.addFlashAttribute("message", "Question could not be saved");
        }
        return "redirect:/Question/findAll?id=" + id;
    }
}
