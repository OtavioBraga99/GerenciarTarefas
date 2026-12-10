package dev.portfolio.gerenciartarefas.dtos.usuario;

import dev.portfolio.gerenciartarefas.enums.PerfilUsuario;

import java.time.LocalDateTime;

public record UsuarioResponseDTO(
        Long id,
        String nome,
        String email,
        PerfilUsuario perfil,
        Boolean ativo,
        LocalDateTime dataCadastro
) {
}
