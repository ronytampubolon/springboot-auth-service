package com.ronytampubolon.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/auth")
public class AuthCtrl {
    private final Map<String, String> tokenStore = new HashMap<>();

    @PostMapping("/generate")
    public ResponseEntity<Map<String, String>> generateToken(@RequestBody Map<String, String> credentials) {
        // Simplified: Generate token if username and password match
        String username = credentials.get("username");
        String password = credentials.get("password");
        if (username != null && password != null && isValidCredentials(username, password)) {
            String token = UUID.randomUUID().toString();
            tokenStore.put(token, username); // Store token
            Map<String, String> response = new HashMap<>();
            response.put("x-auth-token", token);
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @GetMapping("/validate")
    public ResponseEntity<Void> validateToken(@RequestHeader("x-auth-token") String token) {
        // Check if token exists in store
        if (tokenStore.containsKey(token)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    // Simplified credential check (replace with proper auth logic)
    private boolean isValidCredentials(String username, String password) {
        return "user".equals(username) && "password".equals(password);
    }
}
