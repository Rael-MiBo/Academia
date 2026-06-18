DROP DATABASE IF EXISTS fitmanager;
CREATE DATABASE fitmanager CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE fitmanager;

CREATE TABLE usuario (
    idUsuario INT AUTO_INCREMENT PRIMARY KEY,
    login VARCHAR(50) NOT NULL UNIQUE,
    senha VARCHAR(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE aluno (
    idAluno INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    cpf VARCHAR(20) NOT NULL,
    telefone VARCHAR(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE matricula (
    idMatricula INT AUTO_INCREMENT PRIMARY KEY,
    dataInicio VARCHAR(20) NOT NULL,
    plano VARCHAR(20) NOT NULL,
    valor DOUBLE NOT NULL,
    idaluno INT NOT NULL,
    FOREIGN KEY (idaluno) REFERENCES aluno(idAluno) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO usuario (login, senha) VALUES
('admin', 'admin123'),
('joao', 'joao123'),
('maria', 'maria123');

INSERT INTO aluno (nome, cpf, telefone) VALUES
('João Silva', '123.456.789-00', '(11) 98765-4321'),
('Maria Santos', '987.654.321-00', '(11) 91234-5678'),
('Pedro Oliveira', '456.789.123-00', '(11) 99876-5432'),
('Ana Costa', '321.654.987-00', '(11) 92345-6789'),
('Carlos Lima', '789.123.456-00', '(11) 93456-7890');

INSERT INTO matricula (dataInicio, plano, valor, idaluno) VALUES
('2024-01-15', 'Mensal', 150.00, 1),
('2024-02-01', 'Trimestral', 400.00, 2),
('2024-01-20', 'Anual', 1200.00, 3),
('2024-03-10', 'Mensal', 150.00, 4),
('2024-02-15', 'Trimestral', 400.00, 5);
