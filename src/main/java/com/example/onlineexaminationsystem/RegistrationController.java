package com.example.onlineexaminationsystem;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegistrationController {

    private static final Logger LOGGER = LoggerFactory.getLogger(RegistrationController.class);
    private static final String ADMIN_USERNAME = "admin";

    public static final Map<String, Student> students = new ConcurrentHashMap<>();

    private final String adminPassword;

    public RegistrationController(@Value("${app.admin.password:}") String adminPassword) {
        this.adminPassword = adminPassword;
    }

    @PostConstruct
    void initializeAdmin() {
        if (adminPassword.isBlank()) {
            LOGGER.warn("Admin account is disabled because ADMIN_PASSWORD is not configured.");
            return;
        }
        students.put(ADMIN_USERNAME, new Student(
                "Administrator", "admin@example.com", ADMIN_USERNAME, adminPassword));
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

        if (ADMIN_USERNAME.equals(username.trim())) {
            model.addAttribute("error", "That username is reserved.");
            return "registration";
        }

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