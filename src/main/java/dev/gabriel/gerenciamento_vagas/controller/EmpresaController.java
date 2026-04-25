package dev.gabriel.gerenciamento_vagas.controller;

import dev.gabriel.gerenciamento_vagas.dto.EmpresaCreateDTO;
import dev.gabriel.gerenciamento_vagas.dto.EmpresaResponseDTO;
import dev.gabriel.gerenciamento_vagas.model.Empresa;
import dev.gabriel.gerenciamento_vagas.service.EmpresaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/empresas")
public class EmpresaController {

    @Autowired
    private EmpresaService empresaService;

    @PostMapping
    public ResponseEntity<EmpresaResponseDTO> criarEmpresa(@Valid @RequestBody EmpresaCreateDTO dto) {
        Empresa empresa = new Empresa();
        empresa.setNome(dto.nome());
        empresa.setCnpj(dto.cnpj());
        empresa.setEndereco(dto.endereco());
        empresa.setCidade(dto.cidade());

        Empresa empresaCriada = empresaService.criarEmpresa(empresa);
        EmpresaResponseDTO response = mapToResponseDTO(empresaCriada);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<EmpresaResponseDTO>> listarTodasEmpresas() {
        List<Empresa> empresas = empresaService.listarTodasEmpresas();
        List<EmpresaResponseDTO> responses = empresas.stream().map(this::mapToResponseDTO).collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpresaResponseDTO> buscarEmpresaPorId(@PathVariable Long id) {
        Empresa empresa = empresaService.buscarEmpresaPorId(id);
        return ResponseEntity.ok(mapToResponseDTO(empresa));
    }

    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<EmpresaResponseDTO>> buscarEmpresasPorNome(@PathVariable String nome) {
        List<Empresa> empresas = empresaService.buscarEmpresasPorNome(nome);
        List<EmpresaResponseDTO> responses = empresas.stream().map(this::mapToResponseDTO).collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/cnpj/{cnpj}")
    public ResponseEntity<EmpresaResponseDTO> buscarEmpresaPorCnpj(@PathVariable String cnpj) {
        Empresa empresa = empresaService.buscarEmpresaPorCnpj(cnpj);
        return ResponseEntity.ok(mapToResponseDTO(empresa));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarEmpresa(@PathVariable Long id) {
        empresaService.deletarEmpresa(id);
        return ResponseEntity.noContent().build();
    }

    private EmpresaResponseDTO mapToResponseDTO(Empresa empresa) {
        return new EmpresaResponseDTO(
            empresa.getId(),
            empresa.getNome(),
            empresa.getCnpj(),
            empresa.getEndereco(),
            empresa.getCidade()
        );
    }
}