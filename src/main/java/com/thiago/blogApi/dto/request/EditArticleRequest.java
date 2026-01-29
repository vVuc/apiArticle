package com.thiago.blogApi.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.util.Set;

@Data
public class EditArticleRequest {
    @Length(max = 130)
    private String title;
    @Length(max = 10000)
    private String content;
    @Size(min = 1,max = 5,message = "O artigo deve ter ao menos 1 categoria e no máximo 5")
    private Set<Long> categoriesId;
    @NotNull(message = "O articleId é obrigatório")
    private Long articleId;
}
