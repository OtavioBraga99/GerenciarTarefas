package dev.portfolio.gerenciartarefas.execptions;

public class UsuarioNaoEncontradoException extends RuntimeException{

    public UsuarioNaoEncontradoException(String message){
        super (message);
    }
}
