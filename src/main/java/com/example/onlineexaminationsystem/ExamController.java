package com.example.onlineexaminationsystem;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class ExamController {

    private final QuestionService questionService;

    public ExamController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping("/exams")
    public String showExams(Model model, HttpSession session) {
        if (session.getAttribute("username") == null || "admin".equals(session.getAttribute("username"))) {
            return "redirect:/login";
        }

        Map<String, String> exams = questionService.getExams();
        Map<String, Integer> questionCounts = new LinkedHashMap<>();
        exams.keySet().forEach(exam -> questionCounts.put(exam, questionService.getQuestions(exam).size()));
        model.addAttribute("exams", exams);
        model.addAttribute("questionCounts", questionCounts);

        return "exam";
    }

    @PostMapping("/submit-exam")
    public String submitExam(
            @RequestParam("exam") String exam,
            @RequestParam Map<String, String> answers,
            Model model,
            HttpSession session) {
        if (session.getAttribute("username") == null || "admin".equals(session.getAttribute("username"))) {
            return "redirect:/login";
        }

        List<Question> questions = questionService.getQuestions(exam);
        if (questions.isEmpty()) {
            return "redirect:/exams";
        }

        int score = 0;
        int total = questions.size();

        for (Question question : questions) {

            String selectedAnswer = answers.get("q" + question.getId());

            String correctAnswer = question.getCorrectAnswer();

            if (selectedAnswer != null && correctAnswer != null) {

                if (selectedAnswer.trim().equalsIgnoreCase(
                        correctAnswer.trim())) {

                    score++;
                }
            }
        }

        double percentage = 0;

        if (total > 0) {
            percentage = (score * 100.0) / total;
        }

        String status = percentage >= 40 ? "PASS" : "FAIL";

        model.addAttribute("exam", exam);
        model.addAttribute("score", score);
        model.addAttribute("total", total);
        model.addAttribute("percentage", percentage);
        model.addAttribute("status", status);

        return "result";
    }
}
