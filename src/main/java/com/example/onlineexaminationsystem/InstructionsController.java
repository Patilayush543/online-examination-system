package com.example.onlineexaminationsystem;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class InstructionsController {

    private final QuestionService questionService;

    public InstructionsController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping("/instructions")
    public String showInstructions(
            @RequestParam("exam") String exam,
            Model model,
            HttpSession session) {
        if (session.getAttribute("username") == null || "admin".equals(session.getAttribute("username"))) {
            return "redirect:/login";
        }

        String examName = questionService.getExams().get(exam);
        if (examName == null) {
            return "redirect:/exams";
        }

        model.addAttribute("exam", exam);
        model.addAttribute("examName", examName);
        model.addAttribute("questionCount", questionService.getQuestions(exam).size());

        return "instruction";
    }
}