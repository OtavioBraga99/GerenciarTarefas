package dev.portfolio.gerenciartarefas.service;

import dev.portfolio.gerenciartarefas.dtos.comentario.ComentarioResponseDTO;
import dev.portfolio.gerenciartarefas.entitys.Chamado;
import dev.portfolio.gerenciartarefas.entitys.Comentario;
import dev.portfolio.gerenciartarefas.entitys.Usuario;
import dev.portfolio.gerenciartarefas.enums.StatusChamado;
import dev.portfolio.gerenciartarefas.execptions.AcessoNegadoException;
import dev.portfolio.gerenciartarefas.execptions.RecursoNaoEncontradoException;
import dev.portfolio.gerenciartarefas.execptions.RegraNegocioException;
import dev.portfolio.gerenciartarefas.mapper.ComentarioMapper;
import dev.portfolio.gerenciartarefas.repositorys.ChamadoRepository;
import dev.portfolio.gerenciartarefas.repositorys.ComentarioRepository;
import dev.portfolio.gerenciartarefas.repositorys.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComentarioService {

    private final ComentarioRepository repository;
    private final ChamadoRepository chamados;
    private final UsuarioRepository usuarios;

    public ComentarioService(ComentarioRepository repository, ChamadoRepository chamados, UsuarioRepository usuarios) {
        this.repository = repository;
        this.chamados = chamados;
        this.usuarios = usuarios;
    }

    public ComentarioResponseDTO criar(Long chamadoId, String mensagem, String email){

        Chamado chamado = chamados.findById(chamadoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Chamado não encontrado"));

        Usuario usuario = usuarios.findByEmail(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));

        boolean permitido = usuario.getPerfil().name().equals("ADMINISTRADOR") ||
                (chamado.getCliente().getId().equals(usuario.getId())) ||
                (chamado.getTecnico() != null && chamado.getTecnico().getId().equals(usuario.getId()));

        if (!permitido) throw new AcessoNegadoException();

        if (chamado.getStatus() == StatusChamado.FECHADO || chamado.getStatus() == StatusChamado.CANCELADO)
            throw new RegraNegocioException("Não é possível comentar em chamado finalizado");

        Comentario comentario = new Comentario();
        comentario.setChamado(chamado);
        comentario.setAutor(usuario);
        comentario.setMensagem(mensagem);

        return ComentarioMapper.toDTO(repository.save(comentario));
    }

    @Transactional
    public List<ComentarioResponseDTO> Listar(Long id) {
        return repository.findByChamadoIdOrderByDataCriacaoAsc(id)
                .stream()
                .map(ComentarioMapper::toDTO)
                .toList();
    }

}
