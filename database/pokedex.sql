CREATE DATABASE pokedex;

CREATE TABLE entrenadores (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL
);

CREATE TABLE pokemon (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    tipo VARCHAR(50) NOT NULL,
    nivel INTEGER NOT NULL CHECK (nivel BETWEEN 1 AND 100),
    fecha_captura DATE,
    entrenador_id BIGINT NOT NULL,

    CONSTRAINT fk_pokemon_entrenador
        FOREIGN KEY (entrenador_id)
        REFERENCES entrenadores(id)
        ON DELETE CASCADE
);