package org.example;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.example.service.JogoService;

@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Bean
    CommandLineRunner demo(JogoService jogoService) {
        return args -> {

            jogoService.cadastrarJogo("Elden Ring", "Souls-like");
            jogoService.cadastrarJogo("Dark Souls 3", "Souls-like");
            jogoService.cadastrarJogo("The Witcher 3", "RPG");

            jogoService.criarRelacionamentoSimilar("Elden Ring", "Dark Souls 3");
            jogoService.criarRelacionamentoSimilar("Elden Ring", "The Witcher 3");

            System.out.println("Dados inseridos com sucesso!");
        };
    }
}