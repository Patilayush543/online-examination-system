package com.example.onlineexaminationsystem;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegistrationController {

    public static final Map<String, Student> students = new ConcurrentHashMap<>();

    static {
        students.put("admin", new Student("Administrator", "admin@example.com", "admin", "admin123"));
    }

    @GetMapping("/register")
    public String showRegistrationPage() {
        return "registration";
    }

    @PostMapping("/register")
    public String registerStudent(
            @RequestParam("fullname") String fullname,
            @RequestParam("email") String email,
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            @RequestParam("confirmPassword") String confirmPassword,
            Model model) {

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Passwords do not match!");
            return "registration";
        }

        Student student = new Student(fullname.trim(), email.trim(), username.trim(), password);
        if (students.putIfAbsent(username.trim(), student) != null) {
            model.addAttribute("error", "Username already exists!");
            return "registration";
        }

        return "redirect:/login";
    }
}