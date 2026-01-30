package com.thiago.blogApi.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Valida se os dados da requisição de criação de categoria, foram recebidos em um formato esperado pelo sistema
 */
@Data
public class CreaterCategoryRequest {
    @NotBlank(message = "O name é obrigatório")
    private String name;
}
