package dev.portfolio.gerenciartarefas.service;

import dev.portfolio.gerenciartarefas.dtos.historico.HistoricoResponseDTO;
import dev.portfolio.gerenciartarefas.entitys.Chamado;
import dev.portfolio.gerenciartarefas.entitys.HistoricoChamado;
import dev.portfolio.gerenciartarefas.entitys.Usuario;
import dev.portfolio.gerenciartarefas.mapper.HistoricoMapper;
import dev.portfolio.gerenciartarefas.repositorys.HistoricoChamadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HistoricoChamadoService {

    private final HistoricoChamadoRepository repository;

    public HistoricoChamadoService(HistoricoChamadoRepository repository){
        this.repository = repository;
    }

    public void registrar(
            Chamado chamado,
            Usuario responsavel,
            dev.portfolio.gerenciartarefas.enums.StatusChamado anterior,
            String descricao)
    {
        HistoricoChamado historico = new HistoricoChamado();
        historico.setChamado(chamado);
        historico.setResponsavel(responsavel);
        historico.setStatusAnterior(anterior);
        historico.setStatusNovo(chamado.getStatus());
        historico.setDescricao(descricao);
        repository.save(historico);
    }

    public List<HistoricoResponseDTO> listar(Long chamadoId){
        return repository.findByChamadoIdOrderByDataAltercaoAsc(chamadoId)
                .stream()
                .map(HistoricoMapper::toDTO)
                .toList();
    }
}
