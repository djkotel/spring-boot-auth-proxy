package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @GetMapping("/authorize")
    public String authorize(@RequestParam String user, @RequestParam String password) {
        if ("admin".equals(user) && "123".equals(password)) {
            return "✅ Authorized: Welcome, " + user + "!";
        }
        return "❌ Authorization failed for user: " + user;
    }
}
