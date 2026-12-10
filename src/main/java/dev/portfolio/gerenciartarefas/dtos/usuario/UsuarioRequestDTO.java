package dev.portfolio.gerenciartarefas.dtos.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioRequestDTO(

        @NotBlank(message = "O nome é obrigatório!")
        @Size(min = 3, max = 150, message = "O nome deve ter entre 3 a 150 caracteres")
        String nome,

        @NotBlank(message = "Email obrigatorio")
        @Email(message = "Email inválido")
        @Size(max = 150, message = "O email não pode ter mais que 150 caracters")
        String email,

        @NotBlank(message = "Senha obrigatoria")
        @Size(min = 6, message = "Sua senha deve ter no minimo 6 digitos!")
        String senha
) {
}
