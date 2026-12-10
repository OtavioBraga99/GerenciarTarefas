package dev.portfolio.gerenciartarefas.repositorys;

import dev.portfolio.gerenciartarefas.entitys.Chamado;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChamadoRepository extends JpaRepository<Chamado, Long> {

    // Busca todos os chamados pertencentes a determinado cliente.
    List<Chamado> findByClienteId(Long clienteId);

    // Busca todos os chamados atribuídos a determinado técnico.
    List<Chamado> findByTecnicoId(Long tecnicoId);

    // Busca chamados que ainda não possuem técnico e estão abertos.
    List<Chamado> findByTecnicoIsNullAndStatus(dev.portfolio.gerenciartarefas.enums.StatusChamado status);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from Chamado c where c.id = :id")
    Optional<Chamado> buscarPorIdComBloqueio(@Param("id")Long id);
}
