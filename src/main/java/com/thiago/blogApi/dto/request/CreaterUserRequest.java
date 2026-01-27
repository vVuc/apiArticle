package com.thiago.blogApi.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreaterUserRequest {

    @NotBlank
    @Size(max = 100,min = 1,message = "Nome deve estar entra 100 e 1 caracters")
    private String name;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(min = 8,message = "A senha dever ter ao menos 8 caracters")    
    private String password;

}
