package dev.portfolio.gerenciartarefas.dtos.categoria;

public record CategoriaResponseDTO(
        Long id,
        String nome,
        String descricao,
        Boolean ativa
) {
}
