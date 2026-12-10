package dev.portfolio.gerenciartarefas.dtos.chamado;

import dev.portfolio.gerenciartarefas.enums.PrioridadeDeChamado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChamadoUpdateDTO(
        @NotBlank
        String titulo,

        @NotBlank
        String descricao,

        @NotNull
        PrioridadeDeChamado prioridade,

        @NotNull
        Long categoriaId
) {
}
