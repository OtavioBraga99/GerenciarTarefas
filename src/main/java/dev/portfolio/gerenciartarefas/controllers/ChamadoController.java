package dev.portfolio.gerenciartarefas.controllers;

import dev.portfolio.gerenciartarefas.dtos.chamado.ChamadoRequestDTO;
import dev.portfolio.gerenciartarefas.dtos.chamado.ChamadoResponseDTO;
import dev.portfolio.gerenciartarefas.dtos.chamado.JustificativaDTO;
import dev.portfolio.gerenciartarefas.service.ChamadoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    private final ChamadoService service;

    public ChamadoController(ChamadoService service) {
        this.service = service;
    }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ChamadoResponseDTO abrir(@Valid @RequestBody ChamadoRequestDTO dto, Authentication auth) {
        return service.abrir(dto, auth.getName());
    }

    @GetMapping @ResponseStatus(HttpStatus.OK)
    public List<ChamadoResponseDTO> listar(Authentication auth) {
        return service.listar(auth.getName());
    }

    @GetMapping("/{id}") @ResponseStatus(HttpStatus.OK)
    public ChamadoResponseDTO buscar(@PathVariable Long id, Authentication auth) {
        return service.buscar(id, auth.getName());
    }

    @PostMapping("/{id}/assumir") @ResponseStatus(HttpStatus.OK)
    public ChamadoResponseDTO assumir(@PathVariable Long id, Authentication auth){
        return service.assumir(id, auth.getName());
    }

    @PostMapping("/{id}/resolver") @ResponseStatus(HttpStatus.OK)
    public ChamadoResponseDTO resolver(@PathVariable Long id, Authentication auth) {
        return service.resolver(id, auth.getName());
    }

    @PostMapping("/{id}/confirmar") @ResponseStatus(HttpStatus.OK)
    public ChamadoResponseDTO confirmar(@PathVariable Long id, Authentication auth) {
        return service.confirmar(id, auth.getName());
    }
    @PostMapping("/{id}/reijeitar-resolucao") @ResponseStatus(HttpStatus.OK)
    public ChamadoResponseDTO rejeitar(@PathVariable Long id, @RequestBody @Valid JustificativaDTO dto, Authentication auth) {
        return service.resolver(id, auth.getName());
    }
    @PostMapping("/{id}/cancelar") @ResponseStatus(HttpStatus.OK)
    public ChamadoResponseDTO cancelar(@PathVariable Long id, Authentication auth) {
        return service.cancelar(id, auth.getName());
    }

}
