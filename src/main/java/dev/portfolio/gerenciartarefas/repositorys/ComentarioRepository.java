package dev.portfolio.gerenciartarefas.repositorys;

import dev.portfolio.gerenciartarefas.entitys.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComentarioRepository extends JpaRepository<Comentario, Long> {
    List<Comentario> findByChamadoIdOrderByDataCriacaoAsc(Long chamadoId);
}
