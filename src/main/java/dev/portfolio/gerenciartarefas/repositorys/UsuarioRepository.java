package dev.portfolio.gerenciartarefas.repositorys;

import dev.portfolio.gerenciartarefas.entitys.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {
}
