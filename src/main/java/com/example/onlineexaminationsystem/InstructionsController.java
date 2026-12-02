package com.example.onlineexaminationsystem;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class InstructionsController {

    @GetMapping("/instructions")
    public String showInstructions(
            @RequestParam("exam") String exam,
            Model model,
            HttpSession session) {
        if (session.getAttribute("username") == null || "admin".equals(session.getAttribute("username"))) {
            return "redirect:/login";
        }

        String examName;

        switch (exam) {

            case "java":
                examName = "Java Programming";
                break;

            case "dbms":
                examName = "Database Management System";
                break;

            case "web":
                examName = "Web Technology";
                break;

            case "ds":
                examName = "Data Structures";
                break;

            default:
                return "redirect:/exams";
        }

        model.addAttribute("exam", exam);
        model.addAttribute("examName", examName);

        return "instruction";
    }
}