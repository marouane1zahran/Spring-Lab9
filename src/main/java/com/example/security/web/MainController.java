package com.example.security.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {

    @GetMapping("/")
    public String welcomeEndpoint() {
        return "Bienvenue sur l'application sécurisée.";
    }

    @GetMapping("/portal/dashboard")
    public String portalAccess() {
        return "Interface accessible aux membres et administrateurs.";
    }

    @GetMapping("/admin-panel/dashboard")
    public String adminAccess() {
        return "Interface d'administration globale.";
    }
}