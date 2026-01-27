package com.thiago.blogApi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

// Define que está classe representa uma entidade
@Entity
// Define regras para a tabela neste caso estamos especificando um nome para a
// tabela
@Table(name = "users")
// Implementa um padrão de builder para criação de objetos
@Builder
@Getter
@Setter
// Cria um constructor vazio
@NoArgsConstructor
// Cria um constructor com todos os campos
@AllArgsConstructor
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
