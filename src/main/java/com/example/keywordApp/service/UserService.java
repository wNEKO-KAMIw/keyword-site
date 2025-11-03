package com.example.keywordApp.service;

import org.springframework.stereotype.Service;

import com.example.keywordApp.entity.User;
import com.example.keywordApp.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User registerAdmin(String name) {
        User u = new User();
        u.setName(name);
        u.setAdmin(true);
        return repo.save(u);
    }

    public User findByName(String name) {
        return repo.findByName(name);
    }
}
