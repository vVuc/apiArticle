package com.thiago.blogApi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

/**
 * Esta classe representa uma entidade tabela chamada categories no banco de dados
 * */
@Entity
@Table(name = "categories")
@Getter
@Setter
@NoArgsConstructor
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name",nullable = false,unique = true)
    private String name;

    @ManyToMany(mappedBy = "categorias")
    private Set<ArticleEntity> articles;

}
