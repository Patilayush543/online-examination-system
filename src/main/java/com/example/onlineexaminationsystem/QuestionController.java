package com.example.onlineexaminationsystem;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping("/take-exam")
    public String showExam(
            @RequestParam(value = "exam", required = false) String exam,
            Model model,
            HttpSession session) {
        if (session.getAttribute("username") == null || "admin".equals(session.getAttribute("username"))) {
            return "redirect:/login";
        }

        if (exam == null || exam.isEmpty()) {
            return "redirect:/exams";
        }

        String examName = questionService.getExams().get(exam);
        if (examName == null) {
            return "redirect:/exams";
        }

        model.addAttribute("exam", exam);
        model.addAttribute("examName", examName);
        model.addAttribute("questions",
                questionService.getQuestions(exam));

        return "take-exam";
    }
}
