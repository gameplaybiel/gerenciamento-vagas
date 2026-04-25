package dev.gabriel.gerenciamento_vagas.service;

import dev.gabriel.gerenciamento_vagas.exception.EmpresaNotFoundException;
import dev.gabriel.gerenciamento_vagas.model.Empresa;
import dev.gabriel.gerenciamento_vagas.repository.EmpresaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpresaService {

    @Autowired
    private EmpresaRepository empresaRepository;

    public Empresa criarEmpresa(Empresa empresa) {
        return empresaRepository.save(empresa);
    }

    public List<Empresa> listarTodasEmpresas() {
        return empresaRepository.findAll();
    }

    public Empresa buscarEmpresaPorId(Long id) {
        return empresaRepository.findById(id)
                .orElseThrow(() -> new EmpresaNotFoundException("Empresa não encontrada com ID: " + id));
    }

    public List<Empresa> buscarEmpresasPorNome(String nome) {
        return empresaRepository.findByNome(nome);
    }

    public Empresa buscarEmpresaPorCnpj(String cnpj) {
        return empresaRepository.findByCnpj(cnpj)
                .orElseThrow(() -> new EmpresaNotFoundException("Empresa não encontrada com CNPJ: " + cnpj));
    }

    public void deletarEmpresa(Long id) {
        if (!empresaRepository.existsById(id)) {
            throw new EmpresaNotFoundException("Empresa não encontrada com ID: " + id);
        }
        empresaRepository.deleteById(id);
    }
}
