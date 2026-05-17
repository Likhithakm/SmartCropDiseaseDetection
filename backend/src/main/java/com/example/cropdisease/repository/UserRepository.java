package com.example.cropdisease.repository;

import com.example.cropdisease.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository
        extends JpaRepository<User, Integer> {

    User findByEmail(String email);
}