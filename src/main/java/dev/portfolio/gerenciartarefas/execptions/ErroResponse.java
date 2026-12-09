package dev.portfolio.gerenciartarefas.execptions;

import java.time.LocalDateTime;

public record ErroResponse(
        int status,
        String message,
        LocalDateTime dateTime
) {
}
