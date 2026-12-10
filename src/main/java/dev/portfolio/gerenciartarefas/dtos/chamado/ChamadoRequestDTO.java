package dev.portfolio.gerenciartarefas.dtos.chamado;

import dev.portfolio.gerenciartarefas.enums.PrioridadeDeChamado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ChamadoRequestDTO(
        @NotBlank @Size(max = 150)
        String titulo,

        @NotBlank
        String descricao,

        @NotNull
        PrioridadeDeChamado prioridade,

        @NotNull
        Long categoriaID
) {


}
