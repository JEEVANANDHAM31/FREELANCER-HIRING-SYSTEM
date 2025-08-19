package com.examly.springapp.controller;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")

public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/register")
    public ResponseEntity<?> registerGetInfo() {
        return ResponseEntity.ok(Map.of(
            "message", "This endpoint only supports POST requests for registration",
            "usage", "Send POST request with JSON body: {name, email, password, role}",
            "example", Map.of(
                "name", "John Doe",
                "email", "john@example.com",
                "password", "password123",
                "role", "CLIENT"
            )
        ));
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody Map<String, String> request) {
        try {
            String name = request.get("name");
            String email = request.get("email");
            String password = request.get("password");
            String roleStr = request.get("role");

            // Validate input
            if (name == null || email == null || password == null || roleStr == null) {
                return ResponseEntity.badRequest().body(Map.of("message", "All fields are required"));
            }

            // Check if user already exists
            if (userRepository.existsByEmail(email)) {
                return ResponseEntity.badRequest().body(Map.of("message", "Email already exists"));
            }

            // Parse role
            User.Role role;
            try {
                role = User.Role.valueOf(roleStr.toUpperCase());
            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().body(Map.of("message", "Invalid role"));
            }

            // Create new user
            User user = new User(name, email, password, role);
            userRepository.save(user);

            return ResponseEntity.ok(Map.of("message", "User registered successfully"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("message", "Registration failed"));
        }
    }

    @GetMapping("/login")
    public ResponseEntity<?> loginGetInfo() {
        return ResponseEntity.ok(Map.of(
            "message", "This endpoint only supports POST requests for login",
            "usage", "Send POST request with JSON body: {email, password}",
            "example", Map.of(
                "email", "user@example.com",
                "password", "password123"
            )
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> request) {
        try {
            String email = request.get("email");
            String password = request.get("password");

            // Validate input
            if (email == null || password == null) {
                return ResponseEntity.badRequest().body(Map.of("message", "Email and password are required"));
            }

            // Find user
            Optional<User> userOptional = userRepository.findByEmail(email);
            if (userOptional.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("message", "Invalid credentials"));
            }

            User user = userOptional.get();

            // Check password (in real app, use password encoder)
            if (!user.getPassword().equals(password)) {
                return ResponseEntity.badRequest().body(Map.of("message", "Invalid credentials"));
            }

            // Create response with user info and token
            Map<String, Object> response = new HashMap<>();
            response.put("token", "jwt-token-placeholder"); // In real app, use JWT
            response.put("user", Map.of(
                "id", user.getId(),
                "name", user.getName(),
                "email", user.getEmail(),
                "role", user.getRole().toString()
            ));

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("message", "Login failed"));
        }
    }
}
