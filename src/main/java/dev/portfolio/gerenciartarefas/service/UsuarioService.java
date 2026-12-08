package dev.portfolio.gerenciartarefas.service;

import dev.portfolio.gerenciartarefas.entitys.UsuarioEntity;
import dev.portfolio.gerenciartarefas.repositorys.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public UsuarioEntity save(UsuarioEntity usuario){
        return repository.save(usuario);
    }

    public UsuarioEntity findById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario não encontrado com esse ID: " + id));
    }

    public List<UsuarioEntity> findAll(){
        return repository.findAll();
    }

    public UsuarioEntity update(Long id, UsuarioEntity usuario){
        UsuarioEntity usuarioExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario não encontrado com esse ID: " + id));

        usuarioExistente.setNome(usuario.getNome());
        usuarioExistente.setEmail(usuario.getEmail());
        usuarioExistente.setSenha(usuario.getSenha());

        return repository.save(usuarioExistente);
    }

    public void delete(Long id){
        if (!repository.existsById(id)) {
            throw new RuntimeException("Usuario não encontrado com esse ID: " + id);
        }
        repository.deleteById(id);
    }

}
