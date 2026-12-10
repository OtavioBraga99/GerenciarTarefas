package dev.portfolio.gerenciartarefas.dtos.historico;

import dev.portfolio.gerenciartarefas.enums.StatusChamado;

import java.time.LocalDateTime;

public record HistoricoResponseDTO(
        Long id,
        StatusChamado statusAnterior,
        StatusChamado statusNovo,
        String descricao,
        LocalDateTime dataAltercao,
        Long responsavelId,
        String responsavelNome
) {
}
