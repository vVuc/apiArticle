package com.thiago.blogApi.repository;

import com.thiago.blogApi.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * É um Repositório de interações entre a entidade CategoryEntity
 * e a tabela do banco de dados chamada Categories
 */
@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity,Long> {
    /**
     * Valida se o nome já está sendo utilizado no banco de dados
     *
     * @param name Nome da categoria
     * @return Boolean True se o nome existir False caso não exista
     */
    Boolean existsByName(String name);
}