package com.example.onlineexaminationsystem;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpSession;

@Controller
public class DashboardController {

    @GetMapping("/dashboard")
    public String showDashboard(HttpSession session, Model model) {
        Object username = session.getAttribute("username");
        if (username == null || "admin".equals(username)) {
            return "redirect:/login";
        }

        Student student = RegistrationController.students.get(username.toString());
        if (student == null) {
            session.invalidate();
            return "redirect:/login";
        }

        model.addAttribute("studentName", student.getFullname());
        return "dashboard";
    }
}