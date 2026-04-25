package dev.gabriel.gerenciamento_vagas.dto;

import dev.gabriel.gerenciamento_vagas.model.FormatoTrabalho;
import dev.gabriel.gerenciamento_vagas.model.Senioridade;
import dev.gabriel.gerenciamento_vagas.model.TipoContratacao;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record VagaCreateDTO(
    @NotBlank(message = "Título é obrigatório")
    String titulo,

    @NotBlank(message = "Descrição é obrigatória")
    String descricao,

    @NotNull(message = "Senioridade é obrigatória")
    Senioridade senioridade,

    @NotNull(message = "Formato de trabalho é obrigatório")
    FormatoTrabalho formatoTrabalho,

    @NotNull(message = "Tipo de contratação é obrigatório")
    TipoContratacao tipoContratacao,

    @NotNull(message = "ID da empresa é obrigatório")
    Long empresaId
) {}
