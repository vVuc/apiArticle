package com.thiago.blogApi.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreaterCategoryRequest {
    @NotBlank(message = "O name é obrigatório")
    private String name;
}
