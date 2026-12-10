package dev.portfolio.gerenciartarefas.dtos.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioUpdateDTO(
        @NotBlank
        String nome,

        @Email @NotBlank
        String email
) {
}
