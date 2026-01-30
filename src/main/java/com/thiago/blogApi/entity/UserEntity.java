package com.thiago.blogApi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

/**
 * Esta classe representa uma entidade tabela chamada users do banco de dados
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", length = 100)
    private String name;

    @Column(name = "email",unique = true,length = 256)
    private String email;
    
    @Column(name = "password",length = 60)
    private String password;

    @OneToMany(mappedBy = "owner")
    private Set<ArticleEntity> articles;

    public UserEntity(String name, String email, String password) {
        this.email = email;
        this.name = name;
        this.password = password;
    }

}
