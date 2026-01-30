package com.thiago.blogApi.repository;

import com.thiago.blogApi.entity.ArticleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * É um Repositório de interações da entidade ArticleEntity
 * com a tabela do banco de dados chamado articles
 */
@Repository
public interface ArticleRepository extends JpaRepository<ArticleEntity,Long > {

}
