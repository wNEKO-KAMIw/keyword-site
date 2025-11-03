package com.example.keywordApp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.keywordApp.entity.Keyword;
import com.example.keywordApp.service.KeywordService;

@Controller
@RequestMapping("/")
public class KeywordActionController {

    private final KeywordService service;

    public KeywordActionController(KeywordService service) {
        this.service = service;
    }

    // トップページ（キーワード入力フォーム）
    @GetMapping
    public String index() {
        return "index"; // templates/index.html
    }

    // キーワードで動作
    @PostMapping("/action")
    public String doAction(@RequestParam String kw, Model model) {
        Keyword keyword = service.findByName(kw);
        if (keyword != null) {
            // キーワードごとの動的コンテンツ
            switch (kw.toLowerCase()) {
                case "neko":
                    model.addAttribute("title", "猫モード 🐱");
                    model.addAttribute("message", "かわいい猫の写真と情報を表示します。");
                    model.addAttribute("image", "/images/neko.gif");
                    break;
                case "inu":
                    model.addAttribute("title", "犬モード 🐶");
                    model.addAttribute("message", "元気な犬の写真と情報を表示します。");
                    model.addAttribute("image", "/images/inu.gif");
                    break;
                default:
                    model.addAttribute("title", kw + " モード");
                    model.addAttribute("message", kw + " に基づく情報を表示します。");
                    model.addAttribute("image", "/images/sakura.gif");
                    break;
            }
        } else {
            model.addAttribute("title", "未登録キーワード");
            model.addAttribute("message", "このキーワードは存在しません。");
            model.addAttribute("image", "/images/nasi.gif");
        }
        return "actionResult"; // templates/actionResult.html
    }
}
