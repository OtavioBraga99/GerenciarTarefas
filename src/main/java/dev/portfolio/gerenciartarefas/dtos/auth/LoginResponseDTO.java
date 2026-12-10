package dev.portfolio.gerenciartarefas.dtos.auth;

public record LoginResponseDTO(
        String token,
        String tipoToken,
        Long expiraEm
) {
}
