package com.example.keywordApp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.keywordApp.service.UserService;

@Controller
public class SetupController {

    private final UserService userService;

    public SetupController(UserService userService) {
        this.userService = userService;
    }

    // 初回管理者登録フォーム
    @GetMapping("/setup")
    public String registerForm() {
        return "setup";  // templates/setup.html
    }

    // 管理者登録処理
    @PostMapping("/setup")
    public String registerAdmin(@RequestParam String name) {
        userService.registerAdmin(name);
        return "redirect:/login";  // 登録後はキーワード一覧にリダイレクト
    }
    
    @GetMapping("/login")
    public String login() {
        return "login"; // templates/login.html
    }
}
