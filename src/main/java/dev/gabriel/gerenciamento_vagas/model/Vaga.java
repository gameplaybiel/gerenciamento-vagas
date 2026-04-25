package dev.gabriel.gerenciamento_vagas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "vaga_db")
public class Vaga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Titulo da vaga é obrigatório")
    @Column(columnDefinition = "TEXT")
    private String titulo;

    @NotBlank(message = "Descrição da vaga é obrigatória")
    @Column(columnDefinition = "TEXT")
    private String descricao;

    @NotNull(message = "Senioridade é obrigatória")
    @Enumerated(EnumType.STRING)
    private Senioridade senioridade;

    @NotNull(message = "Formato de trabalho é obrigatório")
    @Enumerated(EnumType.STRING)
    private FormatoTrabalho formatoTrabalho;

    @NotNull(message = "Tipo de contratação é obrigatório")
    @Enumerated(EnumType.STRING)
    private TipoContratacao tipoContratacao;

    @ManyToOne
    @JoinColumn(name = "empresa_id")
    private Empresa empresa;
}
