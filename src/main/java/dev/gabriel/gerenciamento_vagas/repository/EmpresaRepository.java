package dev.gabriel.gerenciamento_vagas.repository;

import dev.gabriel.gerenciamento_vagas.model.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
    List<Empresa> findByNome(String nome);
    Optional<Empresa> findByCnpj(String cnpj);
}
