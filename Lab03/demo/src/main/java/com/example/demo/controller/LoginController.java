package com.example.demo.controller;

import com.example.demo.model.LoginRequest;
import com.example.demo.model.UserDto;
import com.example.demo.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000") // React frontend
public class LoginController {

    private final UserService userService;

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        UserDto user = userService.loginUser(request.getEmail(), request.getPassword());
        if (user == null) {
            return ResponseEntity.status(401)
                    .body(Map.of("message", "Invalid email or password"));
        }
        return ResponseEntity.ok(Map.of(
                "username", user.getUsername(),
                "role", user.getRole()
        ));
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody LoginRequest request) {
        try {
            String message = userService.registerUser(request.getEmail(), request.getPassword(), "STUDENT");

            if (message.equals("User registered successfully")) {
                // success
                return ResponseEntity.status(201).body(Map.of("message", message));
            } else if (message.equals("User already exists")) {
                // duplicate
                return ResponseEntity.status(409).body(Map.of("message", message));
            } else {
                // invalid input
                return ResponseEntity.badRequest().body(Map.of("message", message));
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(Map.of("message", "Server error"));
        }
    }
}