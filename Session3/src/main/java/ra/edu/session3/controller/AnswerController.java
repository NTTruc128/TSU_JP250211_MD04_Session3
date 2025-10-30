package ra.edu.session3.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.edu.session3.model.Answer;
import ra.edu.session3.model.Question;
import ra.edu.session3.model.dto.AnswerDto;
import ra.edu.session3.service.AnswerService;
import ra.edu.session3.service.QuestionService;

import java.util.List;

@Controller
@RequestMapping("/Answer")

public class AnswerController {

    @Autowired
    private QuestionService questionService;

    @Autowired
    private AnswerService answerService;

    @GetMapping("/findAll")
    public String findAll(@RequestParam("questionId") Long questionId ,Model model) {
        Question question = questionService.findById(questionId);
        model.addAttribute("question", question);

        List<Answer> answers = answerService.findByQuestionId(questionId);
        model.addAttribute("answers", answers);

        return "questionDetails";
    }

    @GetMapping("/initAdd")
    public String initAdd(@RequestParam("questionId") Long questionId, Model model) {
        Question question = questionService.findById(questionId);
        model.addAttribute("question", question);

        AnswerDto answerDto = new AnswerDto();
        model.addAttribute("answerDto", answerDto);
        return "addAnswers";
    }

    @PostMapping("/add")
    public String saveAnswer(@ModelAttribute AnswerDto answerDto,
                             @RequestParam("questionId") Long questionId,
                             BindingResult bindingResult,
                             RedirectAttributes redirectAttributes,
                             Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("answerDto", answerDto);
            return "addAnswers";
        }

       Question question = questionService.findById(questionId);
        model.addAttribute("question", question);

        Answer answer = answerService.save(answerDto, questionId);
        if (answer != null) {
            redirectAttributes.addFlashAttribute("message", "The answer has been saved successfully");
        } else {
            redirectAttributes.addFlashAttribute("message", "The answer could not be saved");
        }
        return "redirect:/Answer/findAll?questionId=" + questionId;
    }
}
