package dev.portfolio.gerenciartarefas.execptions;

public class EmailDuplicadoException extends RuntimeException{

    public EmailDuplicadoException(String message){
        super (message);
    }
}
