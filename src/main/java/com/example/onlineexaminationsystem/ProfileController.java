
package com.example.onlineexaminationsystem;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class ProfileController {

    @GetMapping("/profile")
    public String showProfile(HttpSession session, Model model) {
        Student student = getStudent(session);
        if (student == null) {
            return "redirect:/login";
        }

        model.addAttribute("studentName", student.getFullname());
        model.addAttribute("email", student.getEmail());
        model.addAttribute("phone", student.getPhone());
        model.addAttribute("course", "MCA");
        model.addAttribute("studentId", student.getUsername());
        return "profile";
    }

    @GetMapping("/edit-profile")
    public String editProfile(HttpSession session, Model model) {
        Student student = getStudent(session);
        if (student == null) {
            return "redirect:/login";
        }

        model.addAttribute("studentName", student.getFullname());
        model.addAttribute("email", student.getEmail());
        model.addAttribute("phone", student.getPhone());
        return "edit-profile";
    }

    @PostMapping("/update-profile")
    public String updateProfile(
            @RequestParam("studentName") String studentName,
            @RequestParam("email") String email,
            @RequestParam("phone") String phone,
            HttpSession session) {
        Student student = getStudent(session);
        if (student == null) {
            return "redirect:/login";
        }

        student.setFullname(studentName.trim());
        student.setEmail(email.trim());
        student.setPhone(phone.trim());
        return "redirect:/profile";
    }

    private Student getStudent(HttpSession session) {
        Object username = session.getAttribute("username");
        if (username == null || "admin".equals(username)) {
            return null;
        }
        return RegistrationController.students.get(username.toString());
    }
}