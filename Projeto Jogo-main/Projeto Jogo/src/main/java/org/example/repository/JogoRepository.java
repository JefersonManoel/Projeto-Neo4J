package org.example.repository;

import org.example.model.Jogo;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JogoRepository extends Neo4jRepository<Jogo, String> {
}