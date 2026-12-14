package dev.portfolio.gerenciartarefas.service;

import dev.portfolio.gerenciartarefas.dtos.chamado.ChamadoRequestDTO;
import dev.portfolio.gerenciartarefas.dtos.chamado.ChamadoResponseDTO;
import dev.portfolio.gerenciartarefas.entitys.Chamado;
import dev.portfolio.gerenciartarefas.entitys.Usuario;
import dev.portfolio.gerenciartarefas.enums.PerfilUsuario;
import dev.portfolio.gerenciartarefas.enums.StatusChamado;
import dev.portfolio.gerenciartarefas.execptions.AcessoNegadoException;
import dev.portfolio.gerenciartarefas.execptions.RecursoNaoEncontradoException;
import dev.portfolio.gerenciartarefas.execptions.RegraNegocioException;
import dev.portfolio.gerenciartarefas.mapper.ChamadoMapper;
import dev.portfolio.gerenciartarefas.repositorys.ChamadoRepository;
import dev.portfolio.gerenciartarefas.repositorys.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChamadoService {

    private final ChamadoRepository chamados;
    private final UsuarioRepository usuarios;
    private final CategoriaService categorias;
    private final HistoricoChamadoService historicos;

    public ChamadoService(ChamadoRepository chamados, UsuarioRepository usuarios, CategoriaService categorias, HistoricoChamadoService historicos) {
        this.chamados = chamados;
        this.usuarios = usuarios;
        this.categorias = categorias;
        this.historicos = historicos;
    }

    private Usuario encontrarUsuario(String email) {
        return usuarios.findByEmail(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));
    }

    private Chamado encontrarChamado(Long id) {
        return chamados.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Chamado não encontrado"));
    }

    @Transactional
    public ChamadoResponseDTO abrir(ChamadoRequestDTO dto, String email) {
        Chamado chamado = new Chamado();

        chamado.setTitulo(dto.titulo());
        chamado.setDescricao(dto.descricao());
        chamado.setPrioridade(dto.prioridade());
        chamado.setCategoria(categorias.buscarEntidade(dto.categoriaID()));
        chamado.setCliente(encontrarUsuario(email));
        chamado.setStatus(StatusChamado.ABERTO);

        chamado = chamados.save(chamado);

        historicos.registrar(chamado, chamado.getCliente(), null, "Chamado aberto");

        return ChamadoMapper.toDTO(chamado);
    }

    @Transactional
    public ChamadoResponseDTO buscar(Long id, String email) {
        Chamado c = encontrarChamado(id);
        verificarAcesso(c, email);
        return ChamadoMapper.toDTO(c);
    }

    @Transactional
    public List<ChamadoResponseDTO> listar(String email) {
        Usuario usuario = encontrarUsuario(email);

        List<Chamado> lista = usuario.getPerfil() == PerfilUsuario.ADMINISTRADOR ? chamados.findAll()
                : usuario.getPerfil() == PerfilUsuario.TECNICO ? chamados.findByTecnicoId(usuario.getId())
                : chamados.findByClienteId(usuario.getId());

        return lista.stream().map(ChamadoMapper::toDTO).toList();
    }

    @Transactional
    public ChamadoResponseDTO assumir(Long id, String email) {
        Usuario tecnico = encontrarUsuario(email);

        if (tecnico.getPerfil() != PerfilUsuario.TECNICO)
            throw new AcessoNegadoException();

        Chamado chamado = chamados.buscarPorIdComBloqueio(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Chamado não encontrado"));

        if (chamado.getStatus() != StatusChamado.ABERTO || chamado.getTecnico() != null)
            throw new RegraNegocioException("Chamado não esta disponivel");

        StatusChamado anterior = chamado.getStatus();
        chamado.assumir(tecnico);

        historicos.registrar(chamado, tecnico, anterior,
                "Chamado assumido pelo técnico");

        return ChamadoMapper.toDTO(chamado);
    }

    @Transactional
    public ChamadoResponseDTO resolver(Long id, String email) {
        Usuario tecnico = encontrarUsuario(email);
        Chamado chamado = encontrarChamado(id);

        if (chamado.getTecnico() == null ||
                !chamado.getTecnico().getId().equals(tecnico.getId()))
            throw new AcessoNegadoException();

        if (chamado.getStatus() != StatusChamado.EM_ATENDIMENTO)
            throw new RegraNegocioException("Chamado não está em atendimento");

        StatusChamado anterior = chamado.getStatus();chamado.marcarResolvido();

        historicos.registrar(chamado, tecnico, anterior, "Técnico marcou como resolvido");

        return ChamadoMapper.toDTO(chamado);

    }

    @Transactional
    public ChamadoResponseDTO confirmar(Long id, String email) {
        Chamado chamado = encontrarChamado(id);
        verificarCliente(chamado, email);

        if (chamado.getStatus() != StatusChamado.RESOLVIDO) {
            throw new RegraNegocioException("Chamado não está aguardando confirmação");
        }

        StatusChamado anterior = chamado.getStatus();
        chamado.setStatus(StatusChamado.FECHADO);

        historicos.registrar(chamado, chamado.getCliente(), anterior, "Cliente confirmou a resolução");
        return ChamadoMapper.toDTO(chamado);
    }

    @Transactional
    public ChamadoResponseDTO rejeitar(Long id, String email, String justificativa) {
        Chamado chamado = encontrarChamado(id);
        verificarCliente(chamado, email);

        if (chamado.getStatus() != StatusChamado.RESOLVIDO)
            throw new RegraNegocioException("Chamado não resolvido");

        StatusChamado anterior = chamado.getStatus();
        chamado.reabrir();

        historicos.registrar(chamado, chamado.getCliente(), anterior,
                "Cliente rejeitou a resolução" + justificativa); //falta a justificativa

        return ChamadoMapper.toDTO(chamado);
    }

    @Transactional
    public ChamadoResponseDTO cancelar(Long id, String email) {
        Chamado chamado = encontrarChamado(id);
        Usuario usuario = encontrarUsuario(email);

        if (usuario.getPerfil() != PerfilUsuario.ADMINISTRADOR
                && !chamado.getCliente().getId().equals(usuario.getId()))
                    throw new AcessoNegadoException();

        if (chamado.getStatus() == StatusChamado.FECHADO || chamado.getStatus() == StatusChamado.CANCELADO)
            throw new RegraNegocioException("Chamado ja finaliazado");

        StatusChamado anterior = chamado.getStatus();
        chamado.setStatus(StatusChamado.CANCELADO);
        historicos.registrar(chamado, usuario, anterior, "Chamado cancelado");

        return ChamadoMapper.toDTO(chamado);
    }

    private void verificarCliente(Chamado chamado, String email) {
        if (!chamado.getCliente().getEmail().equals(email))
            throw new AcessoNegadoException();
    }

    private void verificarAcesso(Chamado chamado, String email) {
        Usuario usuario = encontrarUsuario(email);

        if (usuario.getPerfil() == PerfilUsuario.ADMINISTRADOR)
            return;

        if (usuario.getPerfil() == PerfilUsuario.CLIENTE
                && chamado.getCliente().getId().equals(usuario.getId()))
            return;

        if (usuario.getPerfil() == PerfilUsuario.TECNICO
                && chamado.getTecnico() != null
                && chamado.getTecnico().getId().equals(usuario.getId())) ;

        throw new AcessoNegadoException();
    }

}
