package com.example.provafinal.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoriaRequestDTO {

    @NotBlank(message = "O nome da categoria é obrigatorio")
    String nome,

    @NotBlank(message = "A descricao da categoria é obrigatorio")
    String descricao

}


