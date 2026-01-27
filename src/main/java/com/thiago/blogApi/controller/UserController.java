package com.thiago.blogApi.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thiago.blogApi.dto.request.CreaterUserRequest;
import com.thiago.blogApi.service.UserService;

import lombok.AllArgsConstructor;

//Tem o Controller que é para quando eu precisarei retonar paginas html pelo responde
//Tem o RespController que é para retornar dados serializados no body
@RestController
//Mapeia o endereço para acessar os métodos desta classe
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {
    private final UserService userService;
    //Afirma que está classse é um post e que so requisições para do metodo post podem acessala
    @PostMapping
    //ResponseEntity = É A RESPOSTA http que sera enviado apos resolver a requsição 
    //ResponseEntity<Void> significa que não havera body de resposta
    //CreatedUserRequest é o Dto para facilitar validações e manipulação de dados apos o recebimento
    public ResponseEntity<Void> register(@RequestBody CreaterUserRequest request){
        System.out.println("A requisição foi recebida");
    //@RequestBody Resumido: "Pegue o corpo (body) da requisição HTTP e converta para um objeto Java."
        userService.registerUser(request.getName(),request.getEmail(),request.getPassword());
        //TODO: .build()
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
