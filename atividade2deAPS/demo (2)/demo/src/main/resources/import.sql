-- Inserindo Curso
INSERT INTO curso (nome, codigo_curso)
VALUES
('Ciência da Computação', 101),
('Engenharia de Software', 102);

--Inserindo Professor
INSERT INTO professor (nome, especialidade)
VALUES
('Carlos Mendes', 1),
('Fernanda Rocha', 2);

--Inserindo Turma
INSERT INTO turma (codigo_turma, horario, codigo_professor, codigo_curso)
VALUES
('CC-TURMA-01', '08:00 - 10:00', 1, 1),
('ES-TURMA-01', '10:00 - 12:00', 2, 2);

--inserindo Estudante
INSERT INTO estudante (nome, matricula)
VALUES
('Maria Silva', 202301),
('João Souza', 202302),
('Ana Lima', 202303),     
('Pedro Santos', 202304),
('Lucas Almeida', 202305),
('Beatriz Carvalho', 202306),
('Rafaela Costa', 202307),
('Gabriel Ferreira', 202308),
('Camila Martins', 202309),
('Thiago Oliveira', 202310);


INSERT INTO estudante_turma (estudante_codigo, turma_codigo)
VALUES
(1, 1), 
(2, 1),  
(3, 1), 
(4, 1),  
(5, 1);  

INSERT INTO estudante_turma (estudante_codigo, turma_codigo)
VALUES
(6, 2),  
(7, 2), 
(8, 2),  
(9, 2),  
(10, 2); 