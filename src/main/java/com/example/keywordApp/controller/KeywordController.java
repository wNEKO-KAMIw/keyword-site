package com.example.keywordApp.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.keywordApp.entity.Keyword;
import com.example.keywordApp.service.KeywordService;

@Controller
@RequestMapping("/keywords")
public class KeywordController {
    private final KeywordService service;

    public KeywordController(KeywordService service) {
        this.service = service;
    }

    // 一覧表示 + 検索
    @GetMapping
    public String list(@RequestParam(required = false) String q, Model model) {
        List<Keyword> keywords;
        if (q != null && !q.isEmpty()) {
            keywords = service.searchByName(q);
        } else {
            keywords = service.getAllKeywords();
        }
        model.addAttribute("keywords", keywords);
        model.addAttribute("q", q);
        return "keywords";
    }

    // 追加
    @PostMapping
    public String add(@RequestParam String name) {
        service.addKeyword(name);
        return "redirect:/keywords";
    }

    // 削除
    @PostMapping("/delete")
    public String delete(@RequestParam Long id) {
        service.deleteKeyword(id);
        return "redirect:/keywords";
    }

    // 編集画面
    @GetMapping("/edit")
    public String editForm(@RequestParam Long id, Model model) {
        Keyword kw = service.getById(id);
        model.addAttribute("keyword", kw);
        return "editKeyword";
    }

    // 編集保存
    @PostMapping("/edit")
    public String editSave(@RequestParam Long id, @RequestParam String name) {
        service.updateKeyword(id, name);
        return "redirect:/keywords";
    }
}
