package dev.portfolio.gerenciartarefas.execptions;

public class EmailJaCadastradoException extends RuntimeException{

    public EmailJaCadastradoException(){
        super("Este e-mail já esta cadastrado");
    }

    public EmailJaCadastradoException(String message){
        super (message);
    }
}
