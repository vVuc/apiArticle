package com.thiago.blogApi.service;

import com.thiago.blogApi.entity.ArticleEntity;
import com.thiago.blogApi.entity.CategoryEntity;
import com.thiago.blogApi.repository.CategoryRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.thiago.blogApi.entity.UserEntity;
import com.thiago.blogApi.repository.UserRepository;
// orquestra as regras de negocios 
// Se registrar como usuario no sistema

import lombok.RequiredArgsConstructor;

import java.util.Set;

// - Pode se registrar no sistema
// - Quando clicado na tela de *Registrar*
// - Deve inserir os dados de 'Nome Completo', 'Email' e 'Senha'

// * Senha deve ter ao menos 8 caracteres incluindo, uma letra maiuscula.
// * O email deve ser registrado como acesso unico.
// * O nome deve ter limite de 100 caracteres.
@Service
// Estava tendo um problema com a incialização dos metodos final contudo
// utilizando este construtor eu
// vou conseguir inicializar eles automaticamente economizando muitas linhas de
// codigo
@RequiredArgsConstructor
public class UserService {
    private final PasswordEncoder passwordEncoder;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;


    public void registerUser(String name, String email, String password) {
        System.out.println("A requisição está sendo processada");
        if (name.length() > 100) {
            System.out.println("ERRO NOME DE USUARIO MT GRANDE É MAIS DE 1000 AHHHHHH");
        }

        if (password.length() < 8) {
            System.out.println("Erro: a semha é muito pequena é menso de 8 uhhhh");
            return;
        }

        String newPassword = passwordEncoder.encode(password);

        UserEntity usuario = new UserEntity(name, email, newPassword);
        userRepository.save(usuario);
    }

}