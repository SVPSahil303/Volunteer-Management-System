package com.sahil.volunteer_management_system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {
    
    @GetMapping("/login")
    public String login() {

        return "login";
    }

    @GetMapping("/error")
    public String error() {

        return "error";
    }
}
