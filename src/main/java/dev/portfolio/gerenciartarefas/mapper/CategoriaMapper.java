package dev.portfolio.gerenciartarefas.mapper;

import dev.portfolio.gerenciartarefas.dtos.categoria.CategoriaResponseDTO;
import dev.portfolio.gerenciartarefas.entitys.Categoria;

public class CategoriaMapper {

    private CategoriaMapper(){}

    public static CategoriaResponseDTO toDTO(Categoria categoria){
        return new CategoriaResponseDTO(
                categoria.getId(),
                categoria.getNome(),
                categoria.getDescricao(),
                categoria.getAtiva()
        );
    }
}
