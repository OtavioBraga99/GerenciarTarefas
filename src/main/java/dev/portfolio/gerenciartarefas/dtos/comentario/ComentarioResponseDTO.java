package dev.portfolio.gerenciartarefas.dtos.comentario;

import dev.portfolio.gerenciartarefas.entitys.Usuario;

import java.time.LocalDateTime;

public record ComentarioResponseDTO(
        Long id,
        String mensagem,
        LocalDateTime dataCriacao,
        Long autoId,
        String autorNome
) {
}
