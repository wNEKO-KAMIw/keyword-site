package com.example.keywordApp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.keywordApp.entity.Keyword;
import com.example.keywordApp.repository.KeywordRepository;

@Service
public class KeywordService {

    private final KeywordRepository repo;

    public KeywordService(KeywordRepository repo) {
        this.repo = repo;
    }

    // 単一キーワード検索（完全一致）
    public Keyword findByName(String name) {
        return repo.findByName(name);
    }

    // 名前で部分一致検索（検索フォーム用）
    public List<Keyword> searchByName(String name) {
        return repo.findByNameContaining(name);
    }

    // 全件取得
    public List<Keyword> getAllKeywords() {
        return repo.findAll();
    }

    // 追加
    public Keyword addKeyword(String name) {
        Keyword k = new Keyword();
        k.setName(name);
        return repo.save(k);
    }

    // 削除
    public void deleteKeyword(Long id) {
        repo.deleteById(id);
    }

    // 更新
    public void updateKeyword(Long id, String name) {
        Keyword k = repo.findById(id).orElseThrow();
        k.setName(name);
        repo.save(k);
    }

    // IDで取得
    public Keyword getById(Long id) {
        return repo.findById(id).orElseThrow();
    }
}
