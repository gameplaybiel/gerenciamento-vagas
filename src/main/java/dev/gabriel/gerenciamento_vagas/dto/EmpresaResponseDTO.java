package dev.gabriel.gerenciamento_vagas.dto;

public record EmpresaResponseDTO(
    Long id,
    String nome,
    String cnpj,
    String endereco,
    String cidade
) {}
