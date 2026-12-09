package dev.portfolio.gerenciartarefas.service;

import dev.portfolio.gerenciartarefas.dtos.UsuarioRequestDTO;
import dev.portfolio.gerenciartarefas.dtos.UsuarioResponseDTO;
import dev.portfolio.gerenciartarefas.entitys.UsuarioEntity;
import dev.portfolio.gerenciartarefas.execptions.EmailDuplicadoException;
import dev.portfolio.gerenciartarefas.execptions.UsuarioNaoEncontradoException;
import dev.portfolio.gerenciartarefas.repositorys.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public UsuarioResponseDTO save(UsuarioRequestDTO dto) {

        String email = dto.email().trim().toLowerCase();

        if (repository.existsByEmail(email)) {
            throw new EmailDuplicadoException("Este email já esta cadastrado!");
        }

        UsuarioEntity usuario = toEntity(dto);
        usuario.setEmail(email);

        UsuarioEntity usuarioSalvo = repository.save(usuario);

        return toResponse(usuarioSalvo);
    }

    public UsuarioResponseDTO findById(Long id) {
        UsuarioEntity usuario = repository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Usuario não encontrado com ID: " + id));

        return toResponse(usuario);
    }

    public List<UsuarioResponseDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public UsuarioResponseDTO update(Long id, UsuarioRequestDTO dto) {
        UsuarioEntity usuarioExistente = repository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Usuario não encontrado com ID: " + id));

        String email = dto.email().trim().toLowerCase();

        if (repository.existsByEmailAndIdNot(email, id)){
            throw new EmailDuplicadoException("Este email já esta cadastrado!");
        }

        usuarioExistente.setNome(dto.nome());
        usuarioExistente.setEmail(dto.email());
        usuarioExistente.setSenha(dto.senha());

        UsuarioEntity usuarioAtualizado = repository.save(usuarioExistente);

        return toResponse(usuarioAtualizado);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new UsuarioNaoEncontradoException("Usuario não encontrado com ID: " + id);
        }
        repository.deleteById(id);
    }

    public UsuarioEntity toEntity(UsuarioRequestDTO dto) {
        UsuarioEntity usuario = new UsuarioEntity();

        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());
        usuario.setSenha(dto.senha());

        return usuario;
    }

    public UsuarioResponseDTO toResponse(UsuarioEntity usuario) {
        return new UsuarioResponseDTO(
                usuario.getNome(),
                usuario.getEmail()
        );
    }

}
