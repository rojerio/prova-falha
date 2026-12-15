package com.example.provafinal.dto;

import com.example.provafinal.entity.Categoria;

public record CategoriaResponseDTO(
        Long id,
        String nome,
        String descricao
) {
    // Converte a Entity (do banco) no DTO (o que a API devolve)
    public static CategoriaResponseDTO fromEntity(Categoria categoria) {
        return new CategoriaResponseDTO(
                categoria.getId(),
                categoria.getNome(),
                categoria.getDescricao()
        );
    }
}
