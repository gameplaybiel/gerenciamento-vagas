package dev.gabriel.gerenciamento_vagas.dto;

import dev.gabriel.gerenciamento_vagas.model.FormatoTrabalho;
import dev.gabriel.gerenciamento_vagas.model.Senioridade;
import dev.gabriel.gerenciamento_vagas.model.TipoContratacao;

public record VagaResponseDTO(
    Long id,
    String titulo,
    String descricao,
    Senioridade senioridade,
    FormatoTrabalho formatoTrabalho,
    TipoContratacao tipoContratacao,
    EmpresaResponseDTO empresa
) {}
