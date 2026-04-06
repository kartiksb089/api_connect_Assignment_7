package com.restAngularIntegration.apiconnect.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PageController {

    @GetMapping("/home")
    public Map<String, String> home() {
        return Map.of(
            "title", "Home Page",
            "content", "Welcome from Spring Boot!"
        );
    }

    @GetMapping("/contact")
    public Map<String, String> contact() {
        return Map.of(
            "title", "Contact Page",
            "content", "Email: support@example.com"
        );
    }
}
