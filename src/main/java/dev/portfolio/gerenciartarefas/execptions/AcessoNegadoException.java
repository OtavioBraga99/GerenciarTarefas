package dev.portfolio.gerenciartarefas.execptions;

public class AcessoNegadoException extends RuntimeException {

    public AcessoNegadoException() {
        super("Você não tem permissão para esta operação");
    }

    public AcessoNegadoException(String message) {
        super(message);
    }
}
