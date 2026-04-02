package com.example.idor_vulnarability1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.example.idor_vulnarability1.entity.User;
import com.example.idor_vulnarability1.repository.UserRepository;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository repo;

    // ❌ Vulnerable
    @GetMapping("/vulnerable/{id}")
    public User vulnerable(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    @GetMapping("/secure/{id}")
    public User secure(@PathVariable Long id, Authentication auth) {

        String email = auth.getName();
        User loggedUser = repo.findByEmail(email);

        if (loggedUser == null || !loggedUser.getId().equals(id)) {
            throw new RuntimeException("Unauthorized");
        }

        return loggedUser;
    }
}