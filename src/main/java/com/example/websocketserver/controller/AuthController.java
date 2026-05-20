package com.example.websocketserver.controller;

import com.example.websocketserver.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/auth/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");
        
        // Simple authentication - in production, use proper authentication
        if (isValidCredentials(username, password)) {
            String token = jwtUtil.generateToken(username);
            Map<String, String> response = new HashMap<>();
            response.put("token", token);
            response.put("username", username);
            return ResponseEntity.ok(response);
        }
        
        return ResponseEntity.status(401).build();
    }

    private boolean isValidCredentials(String username, String password) {
        // Simple hardcoded credentials for demo purposes
        // In production, use proper authentication (e.g., database lookup)
        return "admin".equals(username) && "password".equals(password) ||
               "user".equals(username) && "password".equals(password);
    }

    @GetMapping("/auth/users")
    public ResponseEntity<Map<String, String[]>> getUsers() {
        Map<String, String[]> response = new HashMap<>();
        response.put("users", new String[]{"admin", "user"});
        response.put("defaultPassword", new String[]{"password"});
        return ResponseEntity.ok(response);
    }
}

