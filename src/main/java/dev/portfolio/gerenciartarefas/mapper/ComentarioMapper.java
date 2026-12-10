package dev.portfolio.gerenciartarefas.mapper;

import dev.portfolio.gerenciartarefas.dtos.comentario.ComentarioResponseDTO;
import dev.portfolio.gerenciartarefas.entitys.Comentario;

public class ComentarioMapper {

    private ComentarioMapper(){}
    public static ComentarioResponseDTO toDTO(Comentario comentario){
        return new ComentarioResponseDTO(
                comentario.getId(),
                comentario.getMensagem(),
                comentario.getDataCriacao(),
                comentario.getAutor().getId(),
                comentario.getAutor().getNome()
        );
    }
}
