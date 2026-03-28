package com.example.security.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @GetMapping("/auth-login")
    public String displayLoginView() {
        return "authentication";
    }
}