package com.sakshi.jobportal.controller;

import com.sakshi.jobportal.entity.User;
import com.sakshi.jobportal.repository.UserRepository;
import com.sakshi.jobportal.util.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    // REGISTER
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userRepository.save(user);
    }

    // LOGIN
    @PostMapping("/login")
    public String login(@RequestBody User user) {
        return userRepository.findAll()
                .stream()
                .filter(u -> u.getEmail().equals(user.getEmail())
                        && u.getPassword().equals(user.getPassword()))
                .findFirst()
                .map(u -> jwtUtil.generateToken(u.getEmail()))
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
    }
}