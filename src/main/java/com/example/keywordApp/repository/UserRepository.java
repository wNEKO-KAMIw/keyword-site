package com.example.keywordApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.keywordApp.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByName(String name);
}
