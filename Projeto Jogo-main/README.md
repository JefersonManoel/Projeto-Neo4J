# 🎮 Projeto Neo4j: Jogos

Este projeto é um tipo de aplicação simples desenvolvida em **Java** com **Spring Boot** que utiliza o banco de dados **Neo4j** para gerenciar jogos e criar conexões de similaridade entre eles através de grafos.

---

## 🚀 Funcionalidades do Sistema

O sistema automatiza três tarefas principais:

### ✅ Cadastro de Jogos
Cria nós no banco de dados contendo:

- Nome do jogo
- Gênero

Exemplo:

- Elden Ring → Souls-like
- The Witcher 3 → RPG

---

### 🔗 Criação de Conexões
Define relações de similaridade entre jogos.

Exemplo:

- Elden Ring → similar a → Dark Souls 3

---

### 🕸️ Organização em Grafo
No Neo4j, os dados ficam organizados visualmente como:

- 🎮 Nós → Jogos
- ➡️ Relacionamentos → Similaridades

---

# 🛠️ Estrutura do Projeto

O código está organizado da seguinte forma:


## 📌 Repositório (`JogoRepository.java`)
Camada utilizada pelo Spring Data Neo4j para realizar operações no banco de dados.

---

## 📌 Serviço (`JogoService.java`)
Contém a lógica principal da aplicação:

- Salvar jogos
- Criar conexões de similaridade
- Gerenciar regras do sistema

---

## 📌 Main (`Main.java`)
Ponto de entrada da aplicação.

Ao executar o projeto, alguns jogos são cadastrados automaticamente para testes, como:

- Elden Ring
- Dark Souls 3
- The Witcher 3

---

# 📦 Como Executar o Projeto

## 1️⃣ Subir o Banco Neo4j com Docker

Execute o comando abaixo:

```bash
docker run --name neo4j \
-p7474:7474 \
-p7687:7687 \
-d \
-e NEO4J_AUTH=neo4j/senha123 \
neo4j
