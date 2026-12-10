package dev.portfolio.gerenciartarefas.dtos.chamado;

import jakarta.validation.constraints.NotBlank;

public record JustificativaDTO(
        @NotBlank
        String justificativa
) {
}
