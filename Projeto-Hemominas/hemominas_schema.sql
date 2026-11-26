CREATE DATABASE IF NOT EXISTS hemominas CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE hemominas;

CREATE TABLE IF NOT EXISTS doador (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(11) UNIQUE NOT NULL,
    telefone VARCHAR(20),
    email VARCHAR(100),
    data_nascimento DATE,
    peso DOUBLE NOT NULL,
    tipo_sanguineo VARCHAR(2) NOT NULL,
    fator_rh VARCHAR(10) NOT NULL,
    sexo_biologico VARCHAR(10) NOT NULL,
    codigo_convite VARCHAR(50),
    indicado_por INT,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (indicado_por) REFERENCES doador(id) ON DELETE SET NULL ON UPDATE CASCADE,
    UNIQUE KEY uk_cpf (cpf),
    UNIQUE KEY uk_codigo_convite (codigo_convite),
    INDEX idx_cpf (cpf),
    INDEX idx_tipo_sanguineo (tipo_sanguineo),
    INDEX idx_indicado_por (indicado_por),
    CHECK (tipo_sanguineo IN ('A', 'B', 'AB', 'O')),
    CHECK (fator_rh IN ('POSITIVO', 'NEGATIVO')),
    CHECK (sexo_biologico IN ('MASCULINO', 'FEMININO'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS funcionario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(11) UNIQUE NOT NULL,
    telefone VARCHAR(20),
    email VARCHAR(100),
    data_nascimento DATE,
    especialidade VARCHAR(100),
    data_contratacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_cpf (cpf),
    INDEX idx_cpf (cpf)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;


CREATE TABLE IF NOT EXISTS unidade (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE,
    endereco VARCHAR(255),
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_nome (nome)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS doacao (
    id INT AUTO_INCREMENT PRIMARY KEY,
    doador_id INT NOT NULL,
    data_agendamento DATE NOT NULL,
    data_efetiva DATETIME,
    status VARCHAR(20) NOT NULL,
    funcionario_id INT,
    unidade_id INT,
    identificador_bolsa VARCHAR(100) UNIQUE,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (doador_id) REFERENCES doador(id) ON DELETE RESTRICT ON UPDATE CASCADE,
    FOREIGN KEY (funcionario_id) REFERENCES funcionario(id) ON DELETE RESTRICT ON UPDATE CASCADE,
    FOREIGN KEY (unidade_id) REFERENCES unidade(id) ON DELETE SET NULL ON UPDATE CASCADE,
    INDEX idx_doador_id (doador_id),
    INDEX idx_data_agendamento (data_agendamento),
    INDEX idx_status (status),
    INDEX idx_funcionario_id (funcionario_id),
    INDEX idx_unidade_id (unidade_id),
    CHECK (status IN ('AGENDADA', 'TRIADA_APTA', 'INAPTA_TEMPORARIA', 'CONCLUIDA', 'CANCELADA'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;


INSERT INTO doador (nome, cpf, telefone, email, data_nascimento, peso, tipo_sanguineo, fator_rh, sexo_biologico, codigo_convite)
VALUES 
('João Silva Santos', '12345678901', '11999999999', 'joao.silva@email.com', '1990-05-15', 75.5, 'O', 'POSITIVO', 'MASCULINO', 'CONVITE2024001'),
('Maria Oliveira Santos', '98765432101', '11988888888', 'maria.oliveira@email.com', '1985-03-22', 62.0, 'A', 'NEGATIVO', 'FEMININO', 'CONVITE2024002'),
('Pedro Costa Ferreira', '55544433322', '11977777777', 'pedro.costa@email.com', '1992-07-10', 80.2, 'B', 'POSITIVO', 'MASCULINO', 'CONVITE2024003'),
('Ana Paula Gomes', '11122233344', '11966666666', 'ana.paula@email.com', '1988-11-08', 58.5, 'AB', 'POSITIVO', 'FEMININO', 'CONVITE2024004'),
('Carlos Henrique Dias', '44455566677', '11955555555', 'carlos.dias@email.com', '1995-02-14', 85.0, 'O', 'NEGATIVO', 'MASCULINO', 'CONVITE2024005');

INSERT INTO doador (nome, cpf, telefone, email, data_nascimento, peso, tipo_sanguineo, fator_rh, sexo_biologico, codigo_convite, indicado_por)
VALUES 
('Lucas Barbosa Silva', '77788899900', '11944444444', 'lucas.barbosa@email.com', '1998-09-20', 72.0, 'A', 'POSITIVO', 'MASCULINO', 'CONVITE2024006', 1),
('Agustinho Carara', '00000000191', '(32) 99999-1234', 'agustinho.teste@example.com', '1985-08-15', 78.5, 'O', 'NEGATIVO', 'MASCULINO', 'CONVITE2024007', 19),
('Zezin da Silva', '00000000353', '(31) 98765-4321', 'zezin.silva@example.com', '1980-03-10', 76.0, 'B', 'POSITIVO', 'MASCULINO', 'ZEZIN2026', NULL);

INSERT INTO funcionario (nome, cpf, telefone, email, data_nascimento, especialidade)
VALUES 
('Dr. Roberto Alves', '99988877766', '11933333333', 'dr.roberto@hemominas.com.br', '1980-01-10', 'Médico Hematologista'),
('Enfermeira Juliana Costa', '66655544433', '11922222222', 'juliana.costa@hemominas.com.br', '1987-06-18', 'Enfermeiro'),
('Técnico Marcelo Silva', '33322211100', '11911111111', 'marcelo.silva@hemominas.com.br', '1993-04-25', 'Técnico de Laboratório'),
('Anakin Skywalker', '00000000272', '11900000001', 'anakin@hemominas.com.br', '1990-06-28', 'Funcionário');

INSERT INTO unidade (nome, endereco)
VALUES 
('Unidade Central Hemominas', 'Avenida Brasil, 1000 - Belo Horizonte'),
('Unidade Sul - Santo Agostinho', 'Rua Ceará, 500 - Belo Horizonte'),
('Unidade Venda Nova', 'Rua das Flores, 200 - Belo Horizonte'),
('Hemominas — Juiz de Fora', 'Avenida Getúlio Vargas, 1500 - Juiz de Fora');

INSERT INTO doacao (doador_id, data_agendamento, data_efetiva, status, funcionario_id, unidade_id, identificador_bolsa)
VALUES 
(1, '2024-11-20', '2024-11-20 08:30:00', 'CONCLUIDA', 1, 1, 'BOLSA001-20241120'),
(2, '2024-11-21', '2024-11-21 09:15:00', 'CONCLUIDA', 2, 2, 'BOLSA002-20241121'),
(3, '2024-11-22', NULL, 'AGENDADA', NULL, 1, 'BOLSA003-20241122'),
(4, '2024-11-23', NULL, 'TRIADA_APTA', 1, 3, 'BOLSA004-20241123'),
(5, '2024-11-24', NULL, 'INAPTA_TEMPORARIA', 3, 1, 'BOLSA005-20241124'),
(1, '2024-11-25', '2024-11-25 10:00:00', 'CONCLUIDA', 2, 2, 'BOLSA006-20241125'),
(8, '2026-11-25', NULL, 'AGENDADA', NULL, 4, NULL),
(19, '2025-01-15', '2025-01-15 10:30:00', 'CONCLUIDA', 1, 4, 'JF-2025-000101'),
(19, '2025-04-20', '2025-04-20 11:00:00', 'CONCLUIDA', 2, 4, 'JF-2025-000102'),
(19, '2025-07-25', '2025-07-25 09:45:00', 'CONCLUIDA', 3, 4, 'JF-2025-000103'),
(19, '2025-10-30', '2025-10-30 14:15:00', 'CONCLUIDA', 4, 4, 'JF-2025-000104'),
(19, '2026-02-10', '2026-02-10 10:00:00', 'CONCLUIDA', 1, 4, 'JF-2026-000105');



UPDATE doacao SET status = 'CANCELADA' WHERE id = 5 AND status != 'CANCELADA';

UPDATE doador SET telefone = '11999999998', email = 'joao.silva.novo@email.com' WHERE cpf = '12345678901';


UPDATE doador SET peso = 76.0 WHERE cpf = '12345678901';


UPDATE funcionario SET especialidade = 'Médico Especialista' WHERE cpf = '99988877766';


UPDATE doacao SET data_efetiva = NOW(), status = 'CONCLUIDA' WHERE id = 3 AND status = 'AGENDADA';



SELECT id, nome, tipo_sanguineo, fator_rh, peso
FROM doador
WHERE tipo_sanguineo = 'O'
ORDER BY nome;


SELECT id, nome, especialidade, data_contratacao
FROM funcionario
ORDER BY especialidade, nome;


SELECT d.id, d.data_agendamento, d.data_efetiva, d.status, d.identificador_bolsa,
       f.nome as funcionario_nome, u.nome as unidade_nome
FROM doacao d
LEFT JOIN funcionario f ON d.funcionario_id = f.id
LEFT JOIN unidade u ON d.unidade_id = u.id
WHERE d.doador_id = 1
ORDER BY d.data_agendamento DESC;


SELECT d.id, doa.nome as doador_nome, doa.tipo_sanguineo, 
       d.data_agendamento, d.data_efetiva, d.status, u.nome as unidade_nome
FROM doacao d
JOIN doador doa ON d.doador_id = doa.id
LEFT JOIN unidade u ON d.unidade_id = u.id
WHERE d.funcionario_id = 1
ORDER BY d.data_efetiva DESC;


SELECT doa.tipo_sanguineo, COUNT(d.id) as total_doacoes
FROM doador doa
LEFT JOIN doacao d ON doa.id = d.doador_id
GROUP BY doa.tipo_sanguineo
ORDER BY total_doacoes DESC;

SELECT d.status, COUNT(*) as total_doações
FROM doacao d
GROUP BY d.status
ORDER BY total_doações DESC;


SELECT doa.id, doa.nome, COUNT(d.id) as total_doacoes
FROM doador doa
LEFT JOIN doacao d ON doa.id = d.doador_id
GROUP BY doa.id, doa.nome
HAVING COUNT(d.id) > 1
ORDER BY total_doacoes DESC;


SELECT d.id, doa.nome as doador_nome, d.data_agendamento, d.status, u.nome as unidade_nome
FROM doacao d
JOIN doador doa ON d.doador_id = doa.id
LEFT JOIN unidade u ON d.unidade_id = u.id
WHERE d.data_agendamento BETWEEN '2024-11-20' AND '2024-11-25'
ORDER BY d.data_agendamento;


SELECT tipo_sanguineo, COUNT(*) as total_doadores, AVG(peso) as peso_medio, 
       MIN(peso) as peso_minimo, MAX(peso) as peso_maximo
FROM doador
GROUP BY tipo_sanguineo
ORDER BY total_doadores DESC;

SELECT doa.id, doa.nome as doador_nome, doa.tipo_sanguineo,
       COALESCE(ind.nome, 'Sem indicador') as indicado_por_nome,
       COUNT(d.id) as doacoes_realizadas
FROM doador doa
LEFT JOIN doador ind ON doa.indicado_por = ind.id
LEFT JOIN doacao d ON doa.id = d.doador_id
GROUP BY doa.id, doa.nome, doa.tipo_sanguineo, ind.nome
ORDER BY doacoes_realizadas DESC;

SELECT doa.id, doa.nome, doa.tipo_sanguineo, doa.fator_rh, 
       MAX(d.data_efetiva) as ultima_doacao
FROM doador doa
LEFT JOIN doacao d ON doa.id = d.doador_id AND d.status = 'CONCLUIDA'
GROUP BY doa.id, doa.nome, doa.tipo_sanguineo, doa.fator_rh
HAVING MAX(d.data_efetiva) IS NULL OR MAX(d.data_efetiva) < DATE_SUB(NOW(), INTERVAL 60 DAY)
ORDER BY doa.nome;

SELECT d.id, doa.nome, d.data_agendamento, d.status, u.nome as unidade
FROM doacao d
JOIN doador doa ON d.doador_id = doa.id
LEFT JOIN unidade u ON d.unidade_id = u.id
WHERE d.funcionario_id IS NULL AND d.status IN ('AGENDADA', 'TRIADA_APTA')
ORDER BY d.data_agendamento;



CREATE TABLE IF NOT EXISTS credencial (
    id INT AUTO_INCREMENT PRIMARY KEY,
    login VARCHAR(50) NOT NULL UNIQUE,
    senha_hash TEXT NOT NULL,
    tipo_perfil VARCHAR(20) NOT NULL,
    doador_id INT,
    funcionario_id INT,
    ativo BOOLEAN DEFAULT TRUE,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (doador_id) REFERENCES doador(id) ON DELETE RESTRICT ON UPDATE CASCADE,
    FOREIGN KEY (funcionario_id) REFERENCES funcionario(id) ON DELETE RESTRICT ON UPDATE CASCADE,
    
    INDEX idx_login (login),
    INDEX idx_doador_id (doador_id),
    INDEX idx_funcionario_id (funcionario_id),
    INDEX idx_ativo (ativo),
    
    CHECK (tipo_perfil IN ('DOADOR', 'FUNCIONARIO')),
    CHECK (
        (tipo_perfil = 'DOADOR' AND doador_id IS NOT NULL AND funcionario_id IS NULL)
        OR
        (tipo_perfil = 'FUNCIONARIO' AND funcionario_id IS NOT NULL AND doador_id IS NULL)
    ),
    
    UNIQUE KEY uk_doador_id (doador_id),
    UNIQUE KEY uk_funcionario_id (funcionario_id)
    
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;


CREATE TABLE IF NOT EXISTS conquista (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE,
    descricao VARCHAR(255),
    requisito_doacoes INT NOT NULL,
    tipo_icone VARCHAR(50),
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    INDEX idx_requisito_doacoes (requisito_doacoes),
    
    CHECK (requisito_doacoes > 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;


CREATE TABLE IF NOT EXISTS conquista_desbloqueada (
    id INT AUTO_INCREMENT PRIMARY KEY,
    doador_id INT NOT NULL,
    conquista_id INT NOT NULL,
    data_desbloqueio TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (doador_id) REFERENCES doador(id) ON DELETE RESTRICT ON UPDATE CASCADE,
    FOREIGN KEY (conquista_id) REFERENCES conquista(id) ON DELETE RESTRICT ON UPDATE CASCADE,
    
    UNIQUE KEY uk_doador_conquista (doador_id, conquista_id),
    INDEX idx_doador_id (doador_id),
    INDEX idx_conquista_id (conquista_id),
    INDEX idx_data_desbloqueio (data_desbloqueio)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;


INSERT INTO conquista (nome, descricao, requisito_doacoes, tipo_icone)
VALUES 
('Primeira Doação', 'Realizou a primeira doação de sangue', 1, 'BRONZE'),
('Coração Solidário', 'Demonstra compromisso contínuo com 3 doações', 3, 'PRATA'),
('Doador Dedicado', 'Herói humanitário que alcançou 5 doações', 5, 'OURO')
ON DUPLICATE KEY UPDATE id=id;



INSERT INTO credencial (login, senha_hash, tipo_perfil, doador_id, ativo)
VALUES ('gutin', '$2a$10$oN1gMEzQ/ZhOqH.lQ2rC6uVUUGNuEDGZrH7j/5B7K/6r3ZOmN0NrC', 'DOADOR', 8, TRUE)
ON DUPLICATE KEY UPDATE id=id;


INSERT INTO credencial (login, senha_hash, tipo_perfil, doador_id, ativo)
VALUES ('zezin', '$2a$10$KP1OWiDN8H/6z7W4v8X2v.JmKqH7K8L9M0N1O2P3Q4R5S6T7U8V9', 'DOADOR', 19, TRUE)
ON DUPLICATE KEY UPDATE id=id;


INSERT INTO credencial (login, senha_hash, tipo_perfil, funcionario_id, ativo)
VALUES ('anakin', '$2a$10$aB8cD6eF4g3H2i1J0kL9mN8oP7qR6sT5uV4wX3yZ2aB1cD0eF9gH', 'FUNCIONARIO', 4, TRUE)
ON DUPLICATE KEY UPDATE id=id;



INSERT INTO conquista_desbloqueada (doador_id, conquista_id, data_desbloqueio)
VALUES 
(19, 1, '2025-01-15 10:30:00'), 
(19, 2, '2025-04-20 11:00:00'), 
(19, 3, '2026-02-10 10:00:00')  
ON DUPLICATE KEY UPDATE id=id;
