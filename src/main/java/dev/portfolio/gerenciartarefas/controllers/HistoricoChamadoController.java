package dev.portfolio.gerenciartarefas.controllers;

import dev.portfolio.gerenciartarefas.dtos.chamado.ChamadoResponseDTO;
import dev.portfolio.gerenciartarefas.dtos.historico.HistoricoResponseDTO;
import dev.portfolio.gerenciartarefas.service.HistoricoChamadoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/chamados/{chamadoId}/historico")
public class HistoricoChamadoController {

    private final HistoricoChamadoService service;

    public HistoricoChamadoController(HistoricoChamadoService service) {
        this.service = service;
    }

    @GetMapping
    public List<HistoricoResponseDTO> listar(@PathVariable Long chamadoId) {
        return service.listar(chamadoId);
    }
}
