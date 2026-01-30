package com.thiago.blogApi.service;

import com.thiago.blogApi.exception.ConflictException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.thiago.blogApi.entity.UserEntity;
import com.thiago.blogApi.repository.UserRepository;
// orquestra as regras de negocios 
// Se registrar como usuario no sistema

import lombok.RequiredArgsConstructor;


/**
 * Serviço que gerências as operações referente ao usuário
 */
@Service
@RequiredArgsConstructor
public class UserService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    /**
     * Registra um novo usuario no sistema
     *
     * @param name nome do usuário
     * @param email email do usuário
     * @param password senha do usuário criptografada
     */
    public void registerUser(String name, String email, String password) {

        if (userRepository.existsByEmail(email)){
            throw new ConflictException("Este email já foi cadastrado");
        }

        String newPassword = passwordEncoder.encode(password);

        UserEntity usuario = new UserEntity(name, email, newPassword);
        userRepository.save(usuario);
    }

}