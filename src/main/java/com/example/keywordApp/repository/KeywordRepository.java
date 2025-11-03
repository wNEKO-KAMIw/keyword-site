package com.example.keywordApp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.keywordApp.entity.Keyword;

public interface KeywordRepository extends JpaRepository<Keyword, Long> {
    Keyword findByName(String name);           // 完全一致
    List<Keyword> findByNameContaining(String name); // 部分一致検索
}
