package dev.gabriel.gerenciamento_vagas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "empresa_db")
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome da empresa é obrigatório")
    @Column(columnDefinition = "TEXT")
    private String nome;

    @NotBlank(message = "CNPJ da empresa é obrigatório")
    private String cnpj;

    @NotBlank(message = "Endereço da empresa é obrigatório")
    @Column(columnDefinition = "TEXT")
    private String endereco;

    @NotBlank(message = "Cidade da empresa é obrigatória")
    @Column(columnDefinition = "TEXT")
    private String cidade;
}
