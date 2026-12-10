package dev.portfolio.gerenciartarefas.repositorys;

import dev.portfolio.gerenciartarefas.entitys.HIstoticoChamado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistoricoChamadoRepository extends JpaRepository<HistoricoChamadoRepository, Long> {
    List<HIstoticoChamado> findByChamadoIdOrderByDataAltercaoAsc(Long chamadoId);
}
