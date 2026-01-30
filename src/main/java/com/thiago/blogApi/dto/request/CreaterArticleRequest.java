package com.thiago.blogApi.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.util.List;

/**
 * Valida se os dados da requisição de criação de usuário, foram recebidos no formato esperado pelo sistema
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreaterArticleRequest {
    @NotBlank(message = "O title é obrigatório")
    @Length(max = 130)
    private String title;
    @NotBlank(message = "O content é obrigatório")
    @Length(max = 10000)
    private String content;
    @Email
    @NotBlank(message = "O ownerEmail é obrigatório")
    private String ownerEmail;
    @NotNull(message = "O categoriesId é um array obrigatório")
    @Size(min = 1,max = 5,message = "O artigo deve ter ao menos 1 categoria e no máximo 5")
    private List<Long> categoriesId;

}
