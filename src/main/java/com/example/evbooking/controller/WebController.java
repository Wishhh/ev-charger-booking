package com.example.evbooking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// Laravel Equivalent: Standard Controller returning views
@Controller
public class WebController {

    @GetMapping("/login")
    public String login() {
        return "login"; // Returns templates/login.html
    }

    @GetMapping("/")
    public String home() {
        return "home"; // Returns templates/home.html
    }
}
