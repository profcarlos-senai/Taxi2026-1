CREATE DATABASE AULAS
\connect aulas

-- 1. Tabela de Motoristas
CREATE TABLE motorista (
                           id SERIAL PRIMARY KEY,
                           nome VARCHAR(100) NOT NULL,
                           fone VARCHAR(20) NOT NULL UNIQUE
);

-- 2. Tabela de Carros
CREATE TABLE carro (
                       id SERIAL PRIMARY KEY,
                       modelo VARCHAR(50) NOT NULL,
                       placa VARCHAR(10) NOT NULL UNIQUE
);

-- 3. Tabela de Viagens (Relacionamento N:N com atributo de data)
CREATE TABLE viagem (
                        id SERIAL PRIMARY KEY,
                        id_motorista INT NOT NULL,
                        id_carro INT NOT NULL,
                        data_viagem DATE NOT NULL,
                        FOREIGN KEY (id_motorista) REFERENCES motorista(id),
                        FOREIGN KEY (id_carro) REFERENCES carro(id)
);