package dev.gabriel.gerenciamento_vagas.exception;

public class VagaNotFoundException extends RuntimeException {
    public VagaNotFoundException(String message) {
        super(message);
    }
}
