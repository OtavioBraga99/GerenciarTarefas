package dev.portfolio.gerenciartarefas.mapper;

import dev.portfolio.gerenciartarefas.dtos.chamado.ChamadoResponseDTO;
import dev.portfolio.gerenciartarefas.entitys.Chamado;

public class ChamadoMapper {

    private ChamadoMapper() {
    }

    public static ChamadoResponseDTO toDto(Chamado chamado) {
        return new ChamadoResponseDTO(
                chamado.getId(),
                chamado.getTitulo(),
                chamado.getDescricao(),
                chamado.getStatus(),
                chamado.getPrioridade(),
                chamado.getDataAbertura(),
                chamado.getDataAtualizacao(),
                chamado.getDataResolucao(),
                chamado.getCliente().getId(), chamado.getCliente().getNome(),
                chamado.getTecnico() == null ? null : chamado.getTecnico().getId(),
                chamado.getTecnico() == null ? null : chamado.getTecnico().getNome(),
                chamado.getCategoria().getId(), chamado.getCategoria().getNome());
    }
}
