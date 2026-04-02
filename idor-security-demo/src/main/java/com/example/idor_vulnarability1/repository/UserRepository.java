package com.example.idor_vulnarability1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.idor_vulnarability1.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}