package com.thiago.blogApi.controller;

import com.thiago.blogApi.dto.request.CreaterArticleRequest;
import com.thiago.blogApi.dto.request.EditArticleRequest;
import com.thiago.blogApi.service.ArticleService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/article")
@AllArgsConstructor
public class ArticleController {
    private final ArticleService articleService;

    @PostMapping
    public ResponseEntity<Void> createArticle(@RequestBody @Valid CreaterArticleRequest articleRequest) {
        System.out.println("createArticle Controller");
        System.out.println(articleRequest.getOwnerEmail());
        articleService.createdArticle(articleRequest.getTitle(), articleRequest.getContent(), articleRequest.getCategoriesId(), articleRequest.getOwnerEmail());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PatchMapping
    public ResponseEntity<String> editArticle(@RequestBody @Valid EditArticleRequest editArticleRequest){
        System.out.println("Entrou no editArticleController");
        articleService.editArticle(editArticleRequest.getTitle(),editArticleRequest.getContent(),editArticleRequest.getCategoriesId(),editArticleRequest.getArticleId());
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Artigo alterado com sucesso");
    }

}
