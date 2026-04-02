package com.example.idor_vulnarability1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.idor_vulnarability1.entity.User;
import com.example.idor_vulnarability1.repository.UserRepository;
import com.example.idor_vulnarability1.security.JwtUtil;

@RestController
public class AuthController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User dbUser = repo.findByEmail(user.getEmail());

        if (dbUser != null && dbUser.getPassword().equals(user.getPassword())) {
            return jwtUtil.generateToken(user.getEmail());
        }

        return "Invalid credentials";
    }
}