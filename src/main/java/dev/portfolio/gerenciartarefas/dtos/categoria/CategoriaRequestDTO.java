package dev.portfolio.gerenciartarefas.dtos.categoria;

import jakarta.validation.constraints.NotBlank;

public record CategoriaRequestDTO(
        @NotBlank
        String nome,
        String descricao
) {
}
