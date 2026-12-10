package dev.portfolio.gerenciartarefas.dtos.chamado;

import dev.portfolio.gerenciartarefas.enums.PrioridadeDeChamado;
import dev.portfolio.gerenciartarefas.enums.StatusChamado;

import java.time.LocalDateTime;

public record ChamadoResponseDTO(
        Long id,
        String titulo,
        String descricao,
        StatusChamado status,
        PrioridadeDeChamado prioridade,
        LocalDateTime dataAbertura,
        LocalDateTime dataAtualizacao,
        LocalDateTime dataResolucao,
        Long clienteId, String clienteNome,
        Long tecnicoId, String tecnicoNome,
        Long categoriaID, String categoriaNome
) {
}
