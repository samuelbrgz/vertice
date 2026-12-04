CREATE TABLE equipe (
	id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	nome VARCHAR(50) NOT NULL UNIQUE,
	sigla VARCHAR(3) NOT NULL UNIQUE
);
CREATE TABLE jogador (
	id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	nome VARCHAR(50) NOT NULL,
	equipe_id INTEGER NOT NULL REFERENCES equipe(id)
);
CREATE TABLE torneio (
	id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	nome VARCHAR(80) NOT NULL UNIQUE
);
CREATE TABLE inscricao (
	id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	equipe_id INTEGER NOT NULL REFERENCES equipe(id),
	torneio_id INTEGER NOT NULL REFERENCES torneio(id),
	UNIQUE (equipe_id, torneio_id)
);
CREATE TABLE resultado (
	id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	torneio_id INTEGER NOT NULL UNIQUE REFERENCES torneio(id),
	equipe1_id INTEGER NOT NULL REFERENCES equipe(id),
	equipe2_id INTEGER NOT NULL REFERENCES equipe(id),
	placar_equipe1 INTEGER NOT NULL CHECK (placar_equipe1 >= 0),
	placar_equipe2 INTEGER NOT NULL CHECK (placar_equipe2 >= 0),
	FOREIGN KEY (equipe1_id, torneio_id)
        REFERENCES inscricao(equipe_id, torneio_id),
        FOREIGN KEY (equipe2_id, torneio_id)
        REFERENCES inscricao(equipe_id, torneio_id)
        CHECK (equipe1_id <> equipe2_id),
	CHECK (placar_equipe1 <> placar_equipe2)
);
