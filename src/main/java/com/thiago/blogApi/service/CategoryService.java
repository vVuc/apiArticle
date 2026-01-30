package com.thiago.blogApi.service;

import com.thiago.blogApi.entity.CategoryEntity;
import com.thiago.blogApi.exception.ConflictException;
import com.thiago.blogApi.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
/**
 * Serviço que gerências as operações referente as categorias
 */
@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    /**
     * Cria uma nova categoria
     *
     * @param name Nome da categoria
     */
    public void createCategory(String name) {
        if (categoryRepository.existsByName(name)) {
            throw new ConflictException("Categoria já existe");
        }
        CategoryEntity newCategory = new CategoryEntity();
        newCategory.setName(name);
        categoryRepository.save(newCategory);
    }
}