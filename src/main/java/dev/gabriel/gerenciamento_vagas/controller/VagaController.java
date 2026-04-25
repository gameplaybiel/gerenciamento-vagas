package dev.gabriel.gerenciamento_vagas.controller;

import dev.gabriel.gerenciamento_vagas.dto.EmpresaResponseDTO;
import dev.gabriel.gerenciamento_vagas.dto.VagaCreateDTO;
import dev.gabriel.gerenciamento_vagas.dto.VagaResponseDTO;
import dev.gabriel.gerenciamento_vagas.model.Empresa;
import dev.gabriel.gerenciamento_vagas.model.Senioridade;
import dev.gabriel.gerenciamento_vagas.model.Vaga;
import dev.gabriel.gerenciamento_vagas.service.EmpresaService;
import dev.gabriel.gerenciamento_vagas.service.VagaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/vagas")
public class VagaController {

    @Autowired
    private VagaService vagaService;

    @Autowired
    private EmpresaService empresaService;

    @PostMapping
    public ResponseEntity<VagaResponseDTO> criarVaga(@Valid @RequestBody VagaCreateDTO dto) {
        Empresa empresa = empresaService.buscarEmpresaPorId(dto.empresaId());
        Vaga vaga = new Vaga();
        vaga.setTitulo(dto.titulo());
        vaga.setDescricao(dto.descricao());
        vaga.setSenioridade(dto.senioridade());
        vaga.setFormatoTrabalho(dto.formatoTrabalho());
        vaga.setTipoContratacao(dto.tipoContratacao());
        vaga.setEmpresa(empresa);

        Vaga vagaCriada = vagaService.criarVaga(vaga);
        VagaResponseDTO response = mapToResponseDTO(vagaCriada);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<VagaResponseDTO>> listarTodasVagas() {
        List<Vaga> vagas = vagaService.listarTodasVagas();
        List<VagaResponseDTO> responses = vagas.stream().map(this::mapToResponseDTO).collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VagaResponseDTO> buscarVagaPorId(@PathVariable Long id) {
        Vaga vaga = vagaService.buscarVagaPorId(id);
        return ResponseEntity.ok(mapToResponseDTO(vaga));
    }

    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<VagaResponseDTO> buscarVagaPorNome(@PathVariable String titulo) {
        Vaga vaga = vagaService.buscarVagaPorNome(titulo);
        return ResponseEntity.ok(mapToResponseDTO(vaga));
    }

    @GetMapping("/senioridade/{senioridade}")
    public ResponseEntity<List<VagaResponseDTO>> buscarVagasPorSenioridade(@PathVariable Senioridade senioridade) {
        List<Vaga> vagas = vagaService.buscarVagasPorSenioridade(senioridade);
        List<VagaResponseDTO> responses = vagas.stream().map(this::mapToResponseDTO).collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarVaga(@PathVariable Long id) {
        vagaService.deletarVaga(id);
        return ResponseEntity.noContent().build();
    }

    private VagaResponseDTO mapToResponseDTO(Vaga vaga) {
        EmpresaResponseDTO empresaDTO = null;
        if (vaga.getEmpresa() != null) {
            empresaDTO = new EmpresaResponseDTO(
                vaga.getEmpresa().getId(),
                vaga.getEmpresa().getNome(),
                vaga.getEmpresa().getCnpj(),
                vaga.getEmpresa().getEndereco(),
                vaga.getEmpresa().getCidade()
            );
        }
        return new VagaResponseDTO(
            vaga.getId(),
            vaga.getTitulo(),
            vaga.getDescricao(),
            vaga.getSenioridade(),
            vaga.getFormatoTrabalho(),
            vaga.getTipoContratacao(),
            empresaDTO
        );
    }
}