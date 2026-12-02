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

        if (!exam.equals("java") &&
            !exam.equals("dbms") &&
            !exam.equals("web") &&
            !exam.equals("ds")) {

            return "redirect:/exams";
        }

        model.addAttribute("exam", exam);

        switch (exam) {
            case "java":
                model.addAttribute("examName", "Java Programming");
                break;

            case "dbms":
                model.addAttribute("examName", "Database Management System");
                break;

            case "web":
                model.addAttribute("examName", "Web Technology");
                break;

            case "software":
                model.addAttribute("examName", "Software Engineering");
                break;

            case "ds":
                model.addAttribute("examName", "Data Structures");
                break;
        }

        model.addAttribute("questions",
                questionService.getQuestions(exam));

        return "take-exam";
    }
}
