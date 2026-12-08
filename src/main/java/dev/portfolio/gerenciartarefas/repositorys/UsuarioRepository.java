package dev.portfolio.gerenciartarefas.repositorys;

import dev.portfolio.gerenciartarefas.entitys.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {
}
