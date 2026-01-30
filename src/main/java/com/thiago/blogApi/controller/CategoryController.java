package com.thiago.blogApi.controller;

import com.thiago.blogApi.dto.request.CreaterCategoryRequest;
import com.thiago.blogApi.service.CategoryService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Maperia as operações referentes as categorias no endereço /category
 */
@RestController
@RequestMapping("/category")
@AllArgsConstructor
public class CategoryController {
    private CategoryService categoryService;

    @PostMapping
    public ResponseEntity<Void> createCategory(@RequestBody @Valid CreaterCategoryRequest categoryRequest) {
        System.out.println("Test");
        categoryService.createCategory(categoryRequest.getName());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
