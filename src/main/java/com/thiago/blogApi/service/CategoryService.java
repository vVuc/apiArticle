package com.thiago.blogApi.service;

import com.thiago.blogApi.entity.CategoryEntity;
import com.thiago.blogApi.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public void createCategory(String name) {
        System.out.println(22323);
        if (!categoryRepository.existsByName(name)) {
            throw new IllegalStateException("Categoria já existe");
        }
        CategoryEntity newCategory = new CategoryEntity();
        newCategory.setName(name);
        categoryRepository.save(newCategory);
    }
}