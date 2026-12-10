package dev.portfolio.gerenciartarefas.entitys;

import dev.portfolio.gerenciartarefas.enums.PrioridadeDeChamado;
import dev.portfolio.gerenciartarefas.enums.StatusChamado;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "chamados")
public class ChamadoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String titulo;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String Descricao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatusChamado status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PrioridadeDeChamado prioridade;

    @Column(nullable = false)
    private LocalDateTime dataAbertura;
    private LocalDateTime dataAtualizacao;
    private LocalDateTime dataResolucao;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private UsuarioEntity cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tecnico_id")
    private UsuarioEntity tecnico;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "categoria_id", nullable = false)
    private CategoriaEntity categoria;

    @PrePersist
    void prePersist(){
        if (dataAbertura == null) dataAbertura = LocalDateTime.now();
        if (dataAtualizacao == null) dataAtualizacao = dataAbertura;
        if (status == null) status = StatusChamado.ABERTO;
    }

    @PreUpdate
    void preUpdate(){
        dataAtualizacao = LocalDateTime.now();
    }

    public void assumir(UsuarioEntity tecnico){
        this.tecnico = tecnico;
        this.status = StatusChamado.EM_ATENDIMENTO;
    }
    public void marcarResolvido(){
        this.status = StatusChamado.RESOLVIDO;
        this.dataResolucao = LocalDateTime.now();
    }
    public void reabrir(){
        this.status = StatusChamado.EM_ATENDIMENTO;
        this.dataResolucao = null;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return Descricao;
    }

    public void setDescricao(String descricao) {
        Descricao = descricao;
    }

    public StatusChamado getStatus() {
        return status;
    }

    public void setStatus(StatusChamado status) {
        this.status = status;
    }

    public PrioridadeDeChamado getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(PrioridadeDeChamado prioridade) {
        this.prioridade = prioridade;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public LocalDateTime getDataResolucao() {
        return dataResolucao;
    }

    public UsuarioEntity getCliente() {
        return cliente;
    }

    public void setCliente(UsuarioEntity cliente) {
        this.cliente = cliente;
    }

    public UsuarioEntity getTecnico() {
        return tecnico;
    }

    public void setTecnico(UsuarioEntity tecnico) {
        this.tecnico = tecnico;
    }

    public CategoriaEntity getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaEntity categoria) {
        this.categoria = categoria;
    }
}
