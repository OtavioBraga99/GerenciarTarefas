package dev.portfolio.gerenciartarefas.service;

import dev.portfolio.gerenciartarefas.dtos.categoria.CategoriaRequestDTO;
import dev.portfolio.gerenciartarefas.dtos.categoria.CategoriaResponseDTO;
import dev.portfolio.gerenciartarefas.entitys.Categoria;
import dev.portfolio.gerenciartarefas.execptions.RecursoNaoEncontradoException;
import dev.portfolio.gerenciartarefas.execptions.RegraNegocioException;
import dev.portfolio.gerenciartarefas.mapper.CategoriaMapper;
import dev.portfolio.gerenciartarefas.repositorys.CategoriaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository categorias){
        this.repository = categorias;
    }

    @Transactional
    public CategoriaResponseDTO criar(CategoriaRequestDTO dto) {
        if (repository.existsByNomeIgnoreCase(dto.nome())) throw new RegraNegocioException("Categoria já cadastrada");
        Categoria categoria = new Categoria();

        categoria.setNome(dto.nome());
        categoria.setDescricao(dto.descricao());
        categoria.setAtiva(true);

        return CategoriaMapper.toDTO(repository.save(categoria));
    }

    @Transactional
    public Categoria buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada"));
    }

    @Transactional
    public List<CategoriaResponseDTO> listar() {
        return repository.findByAtivaTrue()
                .stream()
                .map(CategoriaMapper::toDTO)
                .toList();
    }

    @Transactional
    public CategoriaResponseDTO atualizar(Long id, CategoriaRequestDTO dto){
        Categoria categoria = buscarEntidade(id);

        categoria.setNome(dto.nome());
        categoria.setDescricao(dto.descricao());

        return CategoriaMapper.toDTO(categoria);
    }

    @Transactional
    public void desativar(Long id){
        buscarEntidade(id).desativar();
    }
}
