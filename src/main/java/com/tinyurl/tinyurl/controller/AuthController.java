package com.tinyurl.tinyurl.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.*;
import com.tinyurl.tinyurl.security.JwtUtil;

@RestController
@RequestMapping("/auth") // Class level prefix
public class AuthController {

    // Method level: just use "/login" because "/auth" is already at the top
    @PostMapping("/login") 
    public Map<String, String> login(@RequestBody Map<String, String> req) {
        String username = req.get("username");
        String password = req.get("password");

        // Match your Postman "veeba" and "krs"
        if ("veeba".equals(username) && "krs".equals(password)) {
            String token = JwtUtil.generateToken(username, "ADMIN");
            return Map.of("token", token);
        } else {
            // Returning a 401 status is better than throwing a RuntimeException
            return Map.of("error", "Invalid Credentials");
        }
    }
}