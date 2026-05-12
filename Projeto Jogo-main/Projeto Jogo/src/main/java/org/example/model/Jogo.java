package org.example.model;

import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;
import java.util.HashSet;
import java.util.Set;

@Node
public class Jogo {

    @Id
    private String nome;
    private String genero;


    @Relationship(type = "SIMILAR", direction = Relationship.Direction.OUTGOING)
    private Set<Jogo> similares = new HashSet<>();

    public Jogo() {}

    public Jogo(String nome, String genero) {
        this.nome = nome;
        this.genero = genero;
    }

    public void adicionarSimilar(Jogo jogo) {
        this.similares.add(jogo);
    }


}