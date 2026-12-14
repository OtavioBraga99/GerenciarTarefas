package dev.portfolio.gerenciartarefas.controllers;

import dev.portfolio.gerenciartarefas.dtos.comentario.ComentarioRequestDTO;
import dev.portfolio.gerenciartarefas.dtos.comentario.ComentarioResponseDTO;
import dev.portfolio.gerenciartarefas.service.ComentarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chamados/{chamadoId}/comentarios")
public class ComentarioController {

    private final ComentarioService service;

    public ComentarioController(ComentarioService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ComentarioResponseDTO criar(@PathVariable Long chamadoId, @RequestBody @Valid ComentarioRequestDTO dto, Authentication auth) {
        return service.criar(chamadoId, dto.mensagem(), auth.getName());
    }

    @PostMapping
    public List<ComentarioResponseDTO> listar(@PathVariable Long chamadoId) {
        return service.listar(chamadoId);
    }
}
