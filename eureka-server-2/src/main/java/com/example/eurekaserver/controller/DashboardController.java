package com.example.eurekaserver.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // Logic to retrieve the username from the session or model
        String username = "user"; // Placeholder for actual username retrieval logic
        model.addAttribute("username", username);
        return "dashboard"; // This will map to a dashboard.html file in the templates directory
    }
}
