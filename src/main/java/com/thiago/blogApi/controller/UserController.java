package com.thiago.blogApi.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thiago.blogApi.dto.request.CreaterUserRequest;
import com.thiago.blogApi.service.UserService;

import lombok.AllArgsConstructor;

/**
 * Mapeia as operações referentes ao usuário no endereço /users
 */
@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {
    private final UserService userService;
    @PostMapping
    public ResponseEntity<Void> register(@RequestBody @Valid CreaterUserRequest request){
        System.out.println("A requisição foi recebida");
        userService.registerUser(request.getName(),request.getEmail(),request.getPassword());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
