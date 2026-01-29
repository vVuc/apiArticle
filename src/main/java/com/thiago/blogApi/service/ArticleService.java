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
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ArticleService {
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final ArticleRepository articleRepository;

    public void createdArticle(String title, String content, List<Long> categoriesId, String ownerEmail) {

        //TODO:Eu não gosto deste código ele CONCERTEZA poderia ser mais otimizado
//        userRepository.findByEmail(ownerEmail).ifPresent(owner ->{
//            owner.getName();
//        });
        UserEntity owner = userRepository.findByEmail(ownerEmail)
                .orElseThrow(() -> new BadRequestException("Owner não encontrado"));

        //Set.of(); é um mecanismo para fazer com que um Set se torne imutável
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

    public void editArticle(String title, String content, Set<Long> categoriesId, Long articleId) {
        ArticleEntity editableArticle = articleRepository.findById(articleId).orElseThrow(() -> new BadRequestException("O artigo não foi encontrado"));

        if (title != null) {
            editableArticle.setTitle(title);
        }
//        title.ifPresent(editableArticle::setTitle);

        if (content != null) {
            editableArticle.setContent(content);
        }
//        content.ifPresent(editableArticle::setContent);

        if (categoriesId != null) {
            //Set faz o trabalho de evitar categorias duplicadas, contudo acredito que eu deveria dizer que isto é um erro para o usuário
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

