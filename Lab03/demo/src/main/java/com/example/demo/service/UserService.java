package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.model.UserDto;
import com.example.demo.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserDto loginUser(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);

        if (userOpt.isPresent()) {
            User user = userOpt.get();

            // Compare encrypted password
            if (passwordEncoder.matches(password, user.getPassword())) {
                return new UserDto(user.getEmail(), user.getRole());
            }
        }
        return null;
    }

    public String registerUser(String email, String password, String role) {
        if (userRepository.findByEmail(email).isPresent()) {
            return "User already exists";
        }

        if (email == null || password == null || email.isBlank() || password.isBlank()) {
            return "Email and password are required";
        }

        // Encrypt password before saving
        String hashedPassword = passwordEncoder.encode(password);

        User user = new User(email, hashedPassword, role);
        userRepository.save(user);

        return "User registered successfully";
    }
}
