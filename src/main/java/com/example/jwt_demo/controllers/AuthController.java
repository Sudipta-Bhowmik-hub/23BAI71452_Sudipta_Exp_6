package com.example.jwt_demo.controllers;

import com.example.jwt_demo.security.JwtUtil;
import com.example.jwt_demo.security.TokenBlacklist;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private TokenBlacklist tokenBlacklist;

    // Login endpoint: accepts username/password and returns JWT token
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> userData) {
        String username = userData.get("username");
        String password = userData.get("password");

        // For demo purposes: hardcoded credentials
        if ("admin".equals(username) && "admin123".equals(password)) {
            String token = jwtUtil.generateToken(username);
            return ResponseEntity.ok(Map.of("token", token));
        } else {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }

    // Protected endpoint: requires valid JWT token (validated by JwtFilter)
    @GetMapping("/protected")
    public ResponseEntity<?> protectedRoute() {
        // JwtFilter already validates the token and sets the Authentication in the SecurityContext.
        // If execution reaches here, the request is authenticated.
        return ResponseEntity.ok("Access granted to protected route!");
    }

    // Logout: invalidate the provided token (optional)
    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader(value = "Authorization", required = false) String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.ok("Logged out (no token provided)");
        }

        String token = authHeader.replace("Bearer ", "");
        tokenBlacklist.invalidate(token);
        return ResponseEntity.ok("Logged out (token invalidated)");
    }
}
