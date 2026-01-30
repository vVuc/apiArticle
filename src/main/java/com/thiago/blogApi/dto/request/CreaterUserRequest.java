package com.thiago.blogApi.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Valida se os dados da requisição de criação de usuário, foram recebidos em um formato esperado pelo sistema
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreaterUserRequest {

    @NotBlank(message = "O name é obrigatório")
    @Size(max = 100,min = 1,message = "Nome deve estar entra 100 e 1 caracters")
    private String name;

    @NotBlank(message = "O Email é obrigatório")
    @Email
    private String email;

    @NotBlank(message = "A password é obrigatório")
    @Size(min = 8,message = "A senha dever ter ao menos 8 caracters")    
    private String password;

}
