package com.example.eurekaserver.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        // Return the full path to the login HTML file
        return "login"; // This will map to a login.html file in the templates directory
    }

    @PostMapping("/login")
    public String authenticate(@RequestParam String username, @RequestParam String password, Model model) {
        // Simple authentication logic (replace with real authentication)
        if ("user".equals(username) && "password".equals(password)) {
            model.addAttribute("username", username);
            return "redirect:/dashboard"; // Redirect to dashboard after successful login
        }
        return "login"; // Return to login page if authentication fails
    }

    @GetMapping("/logout")
    public String logout() {
        // Logic to clear the session or security context
        return "redirect:/login"; // Redirect to login page after logout
    }
}
