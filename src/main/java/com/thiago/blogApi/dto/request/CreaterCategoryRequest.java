package com.thiago.blogApi.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreaterCategoryRequest {
    @NotBlank
    private String name;
}
