package dev.gabriel.gerenciamento_vagas.repository;

import dev.gabriel.gerenciamento_vagas.model.Senioridade;
import dev.gabriel.gerenciamento_vagas.model.Vaga;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VagaRepository extends JpaRepository<Vaga, Long> {
    
    Optional<Vaga> findByTitulo(String titulo);
    List<Vaga> findBySenioridade(Senioridade senioridade);
}
