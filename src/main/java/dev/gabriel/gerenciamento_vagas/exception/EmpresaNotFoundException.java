package dev.gabriel.gerenciamento_vagas.exception;

public class EmpresaNotFoundException extends RuntimeException {
    public EmpresaNotFoundException(String message) {
        super(message);
    }
}
