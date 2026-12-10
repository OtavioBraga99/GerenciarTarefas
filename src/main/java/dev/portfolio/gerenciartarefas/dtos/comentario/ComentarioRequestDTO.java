package dev.portfolio.gerenciartarefas.dtos.comentario;

import jakarta.validation.constraints.NotBlank;

public record ComentarioRequestDTO(
        @NotBlank
        String mensagem
) {
}
