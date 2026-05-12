package org.example.service;

import org.example.model.Jogo;
import org.example.repository.JogoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class JogoService {

    @Autowired
    private JogoRepository jogoRepository;


    public Jogo cadastrarJogo(String nome, String genero) {

        if (jogoRepository.findById(nome).isPresent()) {
            throw new RuntimeException("Este jogo já está cadastrado!");
        }
        Jogo jogo = new Jogo(nome, genero);
        return jogoRepository.save(jogo);
    }


    @Transactional
    public void criarRelacionamentoSimilar(String nomeJogo1, String nomeJogo2) {
        Optional<Jogo> jogo1Opt = jogoRepository.findById(nomeJogo1);
        Optional<Jogo> jogo2Opt = jogoRepository.findById(nomeJogo2);

        if (jogo1Opt.isPresent() && jogo2Opt.isPresent()) {
            Jogo j1 = jogo1Opt.get();
            Jogo j2 = jogo2Opt.get();

            j1.adicionarSimilar(j2);

            jogoRepository.save(j1);
            System.out.println("Aresta criada no Neo4j: " + nomeJogo1 + " -> SIMILAR -> " + nomeJogo2);
        } else {
            throw new RuntimeException("Um ou ambos os jogos não foram encontrados para criar a conexão.");
        }
    }
}