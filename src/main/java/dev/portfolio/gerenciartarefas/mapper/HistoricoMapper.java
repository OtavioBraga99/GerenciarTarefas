package dev.portfolio.gerenciartarefas.mapper;

import dev.portfolio.gerenciartarefas.dtos.historico.HistoricoResponseDTO;
import dev.portfolio.gerenciartarefas.entitys.HistoricoChamado;

public class HistoricoMapper {

    private HistoricoMapper(){}

    public static HistoricoResponseDTO toDTO(HistoricoChamado historico) {
        return new HistoricoResponseDTO(
                historico.getId(),
                historico.getStatusAnterior(),
                historico.getStatusNovo(),
                historico.getDescricao(),
                historico.getDataAlteracao(),
                historico.getResponsavel().getId(),
                historico.getResponsavel().getNome()
        );
    }
}
