package com.thiago.blogApi.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreaterArticleRequest {
    @NotBlank
    @Length(max = 130)
    private String title;
    @NotBlank
    @Length(max = 10000)
    private String content;
    @Email
    @NotBlank
    private String ownerEmail;
    @NotBlank
    @Size(min = 1,max = 5,message = "O artigo deve ter ao menos 1 categoria e no máximo 5")
    private Set<Long> categoriesId;

}
