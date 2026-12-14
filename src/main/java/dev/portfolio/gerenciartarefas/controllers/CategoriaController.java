package dev.portfolio.gerenciartarefas.controllers;

import dev.portfolio.gerenciartarefas.dtos.categoria.CategoriaRequestDTO;
import dev.portfolio.gerenciartarefas.dtos.categoria.CategoriaResponseDTO;
import dev.portfolio.gerenciartarefas.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @GetMapping @ResponseStatus(HttpStatus.OK)
    public List<CategoriaResponseDTO> listar() {
        return service.listar();
    }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("HasRole('ADMINISTRADOR')")
    public CategoriaResponseDTO criar(@Valid @RequestBody CategoriaRequestDTO dto) {
        return service.criar(dto);
    }

    @PostMapping @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("HasRole('ADMINISTRADOR')")
    public CategoriaResponseDTO atualizar(@PathVariable Long id, @Valid @RequestBody CategoriaRequestDTO dto) {
        return service.atualizar(id, dto);
    }

    @PostMapping @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("HasRole('ADMINISTRADOR')")
    public void desativar(@PathVariable Long id) {
        service.desativar(id);
    }
}
