package dev.gabriel.gerenciamento_vagas.service;

import dev.gabriel.gerenciamento_vagas.exception.VagaNotFoundException;
import dev.gabriel.gerenciamento_vagas.model.Senioridade;
import dev.gabriel.gerenciamento_vagas.model.Vaga;
import dev.gabriel.gerenciamento_vagas.repository.VagaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VagaService {

    @Autowired
    private VagaRepository vagaRepository;

    public Vaga criarVaga(Vaga vagaCriada){
        return vagaRepository.save(vagaCriada);
    }

    public List<Vaga> listarTodasVagas(){
        return vagaRepository.findAll();
    }

    public Vaga buscarVagaPorId(Long id){
        return vagaRepository.findById(id)
                .orElseThrow(() -> new VagaNotFoundException("Vaga não encontrada com ID: " + id));
    }

    public Vaga buscarVagaPorNome(String titulo){
        return vagaRepository.findByTitulo(titulo)
                .orElseThrow(() -> new VagaNotFoundException("Vaga não encontrada com título: " + titulo));
    }

    public List<Vaga> buscarVagasPorSenioridade(Senioridade senioridade){
        return vagaRepository.findBySenioridade(senioridade);
    }

    public void deletarVaga(Long id){
        if (!vagaRepository.existsById(id)) {
            throw new VagaNotFoundException("Vaga não encontrada com ID: " + id);
        }
        vagaRepository.deleteById(id);
    }
}
