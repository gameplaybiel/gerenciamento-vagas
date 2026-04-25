package dev.gabriel.gerenciamento_vagas.dto;

import jakarta.validation.constraints.NotBlank;

public record EmpresaCreateDTO(
    @NotBlank(message = "Nome da empresa é obrigatório")
    String nome,

    @NotBlank(message = "CNPJ da empresa é obrigatório")
    String cnpj,

    @NotBlank(message = "Endereço da empresa é obrigatório")
    String endereco,

    @NotBlank(message = "Cidade da empresa é obrigatória")
    String cidade
) {}
