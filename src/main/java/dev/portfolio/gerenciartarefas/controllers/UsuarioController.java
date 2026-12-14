package dev.portfolio.gerenciartarefas.controllers;

import dev.portfolio.gerenciartarefas.dtos.usuario.UsuarioRequestDTO;
import dev.portfolio.gerenciartarefas.dtos.usuario.UsuarioResponseDTO;
import dev.portfolio.gerenciartarefas.service.UsuarioService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    public final UsuarioService service;

    public UsuarioController(UsuarioService service){
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponseDTO salvar(@Valid @RequestBody UsuarioRequestDTO dto){
        return service.save(dto);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UsuarioResponseDTO buscarPorId(@PathVariable Long id){
        return service.buscar(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<UsuarioResponseDTO> buscarTodos(){
        return service.findAll();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UsuarioResponseDTO atualizar(@PathVariable Long id, @Valid @RequestBody UsuarioRequestDTO dto, Authentication auth){
        return service.update(id, dto, auth.getName());
    }

    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id, Authentication auth){
        service.delete(id, auth.getName());
        return ResponseEntity.noContent().build();
    }
}
