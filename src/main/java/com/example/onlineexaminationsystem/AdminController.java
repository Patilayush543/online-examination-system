package com.example.onlineexaminationsystem;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class AdminController {

    private final QuestionService questionService;

    public AdminController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping("/admin")
    public String showAdminDashboard(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        model.addAttribute("subjectCount", questionService.getExams().size());
        return "admin-dashboard";
    }

    @GetMapping("/admin/questions")
    public String showQuestions(
            @RequestParam(value = "exam", defaultValue = "java") String exam,
            HttpSession session,
            Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        addQuestionPageData(model, exam);
        return "admin-questions";
    }

    @GetMapping("/admin/subjects")
    public String showSubjects(HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        return "redirect:/admin/questions#subject-form";
    }

    @PostMapping("/admin/subjects")
    public String addSubject(
            @RequestParam String subjectName,
            HttpSession session,
            Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        try {
            String exam = questionService.addSubject(subjectName);
            return "redirect:/admin/questions?exam=" + exam;
        } catch (IllegalArgumentException exception) {
            addQuestionPageData(model, "java");
            model.addAttribute("error", exception.getMessage());
            return "admin-questions";
        }
    }

    @PostMapping("/admin/questions")
    public String addQuestion(
            @RequestParam String exam,
            @RequestParam String question,
            @RequestParam String optionA,
            @RequestParam String optionB,
            @RequestParam String optionC,
            @RequestParam String optionD,
            @RequestParam String correctAnswer,
            HttpSession session,
            Model model) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        if (!correctAnswer.matches("[A-D]")) {
            addQuestionPageData(model, exam);
            model.addAttribute("error", "Select a valid correct answer.");
            return "admin-questions";
        }
        try {
            questionService.addQuestion(exam, question.trim(), optionA.trim(), optionB.trim(),
                    optionC.trim(), optionD.trim(), correctAnswer);
        } catch (IllegalArgumentException exception) {
            addQuestionPageData(model, exam);
            model.addAttribute("error", "Select a valid examination.");
            return "admin-questions";
        }
        return "redirect:/admin/questions?exam=" + exam;
    }

    private void addQuestionPageData(Model model, String selectedExam) {
        Map<String, String> exams = questionService.getExams();
        if (!exams.containsKey(selectedExam)) {
            selectedExam = "java";
        }
        model.addAttribute("exams", exams);
        model.addAttribute("selectedExam", selectedExam);
        model.addAttribute("questions", questionService.getQuestions(selectedExam));
    }

    private boolean isAdmin(HttpSession session) {
        return "admin".equals(session.getAttribute("username"));
    }
}