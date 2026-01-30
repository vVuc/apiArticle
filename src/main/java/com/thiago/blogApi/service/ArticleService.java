package com.thiago.blogApi.service;

import com.thiago.blogApi.entity.ArticleEntity;
import com.thiago.blogApi.entity.CategoryEntity;
import com.thiago.blogApi.entity.UserEntity;
import com.thiago.blogApi.exception.BadRequestException;
import com.thiago.blogApi.repository.ArticleRepository;
import com.thiago.blogApi.repository.CategoryRepository;
import com.thiago.blogApi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/**
 * Serviço que gerências as operações referente ao Artigo
 */
@Service
@RequiredArgsConstructor
public class ArticleService {
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final ArticleRepository articleRepository;

    /**
     * Cria um novo artigo
     *
     * @param title Titulo do artigo
     * @param content Contudo do artigo
     * @param categoriesId Categorias referente ao artigo
     * @param ownerEmail Escritor do artigo
     */
    public void createdArticle(String title, String content, List<Long> categoriesId, String ownerEmail) {
        UserEntity owner = userRepository.findByEmail(ownerEmail)
                .orElseThrow(() -> new BadRequestException("Owner não encontrado"));

        Set<CategoryEntity> categories = new HashSet<>();
        for (Long id : categoriesId) {
            categories.add(categoryRepository.findById(id)
                    .orElseThrow(() -> new BadRequestException("Categoria não encontrada")));
        }

        Long now = Instant.now().toEpochMilli();

        ArticleEntity newArticle = new ArticleEntity();
        newArticle.setTitle(title);
        newArticle.setContent(content);
        newArticle.setCategorias(categories);
        newArticle.setOwner(owner);
        newArticle.setCreatedData(now);

        articleRepository.save(newArticle);
    }

    /**
     * Edita um artigo existente no sistema
     *
     * @param title Opcional titulo do artigo
     * @param content Opcional contudo do artigo
     * @param categoriesId Opcional categorias referente ao artigo
     * @param articleId Id do artigo que sera editado
     */
    public void editArticle(String title, String content, Set<Long> categoriesId, Long articleId) {
        ArticleEntity editableArticle = articleRepository.findById(articleId).orElseThrow(() -> new BadRequestException("O artigo não foi encontrado"));

        if (title != null) {
            editableArticle.setTitle(title);
        }

        if (content != null) {
            editableArticle.setContent(content);
        }

        if (categoriesId != null) {
            Set<CategoryEntity> categories = new HashSet<>();
            for (Long id : categoriesId) {
                categories.add(categoryRepository.findById(id)
                        .orElseThrow(() -> new BadRequestException("Categoria não encontrada")));
            }
            editableArticle.setCategorias(categories);
        }

        articleRepository.save(editableArticle);
    }
}

