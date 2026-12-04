# Vértice

Sistema desktop para gerenciamento de campeonatos de Valorant, inspirado no modelo de equipes parceiras do Valorant Champions Tour (VCT).

Projeto desenvolvido para a disciplina de Programação Orientada a Objetos da UFMT.

## Funcionalidades

- CRUD de equipes.
- CRUD de jogadores.
- CRUD de torneios.
- CRUD de inscrições.
- CRUD de resultados.
- Registro de placares e definição do campeão.
- Controle do limite de seis jogadores por equipe.

## Tecnologias

- Java 26
- Java Swing
- Apache NetBeans
- Maven
- PostgreSQL 17
- JDBC
- Docker

## Arquitetura

O projeto utiliza uma arquitetura em três camadas:

- **View/Controller:** interface gráfica e interação com o usuário.
- **Service:** regras de negócio.
- **Repository:** persistência e acesso ao banco de dados utilizando SQL.

A comunicação entre a interface e o Service é realizada por meio de DTOs.

## Como executar

**Pré-requisitos:** JDK 26, NetBeans, Maven e Docker.

### 1. Criar o container PostgreSQL

```bash
docker run --name vertice-db -e POSTGRES_USER=vertice -e POSTGRES_PASSWORD=vertice123 -e POSTGRES_DB=vertice -p 5432:5432 -v vertice-dados:/var/lib/postgresql/data -d postgres:17
```

### 2. Criar a estrutura do banco de dados

Na pasta raiz do projeto, após o PostgreSQL inicializar, execute:

```bash
docker exec -i vertice-db psql -U vertice -d vertice < schema.sql
```

### 3. Executar o sistema

Abra o projeto no NetBeans e selecione Run Project.

Caso o container já tenha sido criado anteriormente, basta iniciá-lo:

```bash
docker start vertice-db
```

## Banco de dados

O sistema utiliza PostgreSQL 17. A estrutura completa do banco de dados está disponível no arquivo `schema.sql`, localizado na raiz do projeto.
