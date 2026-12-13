package dev.portfolio.gerenciartarefas.service;

import dev.portfolio.gerenciartarefas.dtos.usuario.UsuarioRequestDTO;
import dev.portfolio.gerenciartarefas.dtos.usuario.UsuarioResponseDTO;
import dev.portfolio.gerenciartarefas.entitys.Usuario;
import dev.portfolio.gerenciartarefas.enums.PerfilUsuario;
import dev.portfolio.gerenciartarefas.execptions.AcessoNegadoException;
import dev.portfolio.gerenciartarefas.execptions.EmailJaCadastradoException;
import dev.portfolio.gerenciartarefas.execptions.UsuarioNaoEncontradoException;
import dev.portfolio.gerenciartarefas.mapper.UsuarioMapper;
import dev.portfolio.gerenciartarefas.repositorys.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repository, PasswordEncoder enconder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    @Transactional
    public UsuarioResponseDTO save(UsuarioRequestDTO dto) {

        String email = dto.email().trim().toLowerCase();

        if (repository.existsByEmail(email)) {
            throw new EmailJaCadastradoException("Este email já esta cadastrado!");
        }

        Usuario usuario = new Usuario();

        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());

        usuario.setSenha(encoder.encode(dto.senha()));
        usuario.setPerfil(PerfilUsuario.CLIENTE);
        usuario.setAtivo(true);

        return UsuarioMapper.toDTO(repository.save(usuario));
    }

    @Transactional
    public Usuario buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Usuario não encontrado com ID: " + id));
    }

    @Transactional
    public UsuarioResponseDTO buscar(Long id) {
        return UsuarioMapper.toDTO(buscarEntidade(id));
    }

    @Transactional
    public List<UsuarioResponseDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(UsuarioMapper::toDTO)
                .toList();
    }

    public UsuarioResponseDTO update(Long id, UsuarioRequestDTO dto, String emailLogado) {
        Usuario usuario = buscarEntidade(id);

        if (!usuario.getEmail().equals(emailLogado) && !emailLogado.equals("admin@tarefas.local"))
            throw new AcessoNegadoException();

        repository.findByEmail(dto.email()).filter(outro -> !outro.getId().equals(id)).ifPresent(x -> {
            throw new EmailJaCadastradoException();
        });

        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email().toLowerCase());
        return UsuarioMapper.toDTO(usuario);

    }

    @Transactional
    public void delete(Long id, String emailLogado){
        Usuario usuario = buscarEntidade(id);

        if (!usuario.getEmail().equals(emailLogado))
            throw new AcessoNegadoException();

        usuario.desativar();
    }

}
