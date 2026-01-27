package com.thiago.blogApi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Timestamp;
import java.util.Set;

@Entity//Entidade do banco de dados
@Table(name = "articles")
@Builder//Cria um construtor para cada propriedade
@Getter
@Setter
@NoArgsConstructor//Cria um construtor onde nenhuma propriedade e definida
@AllArgsConstructor//Cria um construtor onde se pode passar todas as propriedades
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

