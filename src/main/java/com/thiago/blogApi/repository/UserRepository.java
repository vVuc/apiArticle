package com.thiago.blogApi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thiago.blogApi.entity.UserEntity;

/**
 * É um Repositório de interações entre a entidade
 * UserEntity e a tabela do banco chamada users
 */
@Repository
public interface UserRepository extends JpaRepository<UserEntity,Long> {

    /**
     * Procura um usuário por email
     *
     * @param email Email do usuário
     * @return Optional Retornar uma a referência do usuário registrada no banco
     */
    Optional<UserEntity> findByEmail(String email);

    /**
     * Verifica se existe um usuário com o email especificado
     *
     * @param email Email do usuario
     * @return Boolean true se o email existir false caso não exista
     */
    Boolean existsByEmail(String email);
}

