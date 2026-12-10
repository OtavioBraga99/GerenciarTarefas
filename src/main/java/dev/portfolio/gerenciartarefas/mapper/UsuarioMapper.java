package dev.portfolio.gerenciartarefas.mapper;

import dev.portfolio.gerenciartarefas.dtos.usuario.UsuarioResponseDTO;
import dev.portfolio.gerenciartarefas.entitys.Usuario;

public class UsuarioMapper {

    private UsuarioMapper(){}

    public static UsuarioResponseDTO toDTO(Usuario usuario){
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getPerfil(),
                usuario.getAtivo(),
                usuario.getDataCadastro());
    }

}
