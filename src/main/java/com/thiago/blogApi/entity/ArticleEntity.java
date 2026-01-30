package com.thiago.blogApi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Timestamp;
import java.util.Set;

/**
 * Está classe representa uma entidade tabela chamada Article do banco de dados
 * */
@Entity
@Table(name = "articles")
@Getter
@Setter
@NoArgsConstructor
public class ArticleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", length = 130,nullable = false)
    private String title;

    @Column(name = "content",length = 10000,nullable = false)
    private String content;
    //Deveria ser uma valor do tipo data contudo ainda não sei como lidar
    //com este valor em java
    @Column(name = "created_data",nullable = false)
    private Long createdData;

    @ManyToMany
    @JoinTable(
        name = "article_category",
        joinColumns = @JoinColumn(name = "article_id"),
        inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<CategoryEntity> categorias;

    @ManyToOne()
    @JoinColumn(name = "user_id")
    private UserEntity owner;

}

