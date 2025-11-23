CREATE DATABASE ejercicio_bd;

use ejercicio_bd;

CREATE TABLE profesor (
	profesor_id INT PRIMARY KEY,
    nombre_p VARCHAR(50),
    apellidos_p VARCHAR(50),
    tel_p INT,
	tutor_p VARCHAR(20));
    
    
CREATE TABLE carrera (
	carrera_id INT PRIMARY KEY,
    nombre_c VARCHAR(50),
    abr_c VARCHAR(50),
    duracion_c INT);

CREATE TABLE alumno (
	matricula_id INT PRIMARY KEY,
    nombre_a VARCHAR(50),
    apellidos_a VARCHAR(50),
    fechanac_a DATE,
    carrera_id INT,
    profesor_id INT,
	FOREIGN KEY (carrera_id) REFERENCES carrera (carrera_id),
    FOREIGN KEY (profesor_id) REFERENCES profesor(profesor_id));
    
CREATE TABLE materia (
	materia_id INT PRIMARY KEY,
    nombre_m VARCHAR(50),
    creditos_m INT,
    semestre_m INT);

CREATE TABLE alumno_materia (
	calificaciones DECIMAL(4,2),
    materia_id int,
    matricula_id INT,
    FOREIGN KEY (materia_id) REFERENCES materia (materia_id),
    FOREIGN KEY (matricula_id) REFERENCES alumno(matricula_id));

CREATE TABLE profesor_materia (
    materia_id int,
    profesor_id INT,
    FOREIGN KEY (materia_id) REFERENCES materia (materia_id),
    FOREIGN KEY (profesor_id) REFERENCES profesor(profesor_id));
    
materiaINSERT  INTO materia
VALUES (1, 'Base De Datos', 100, 5)

INSERT  INTO materia
VALUES (2, 'Programacion OBJ', 100, 5)

INSERT  INTO materia
VALUES (3, 'Teoria de la informacion a', 100, 5)

INSERT  INTO materia
VALUES (4, 'Analisis Numerico', 100, 5)

INSERT  INTO materia
VALUES (5, 'Algoritmia y Optimizacion', 100, 5)

SELECT * FROM materia;

system cls;

INSERT  INTO carrera
VALUES (1, 'Ciencias Computacionales', 'LCC', 10)

INSERT  INTO carrera
VALUES (2, 'Actuaria', 'LA', 9)

INSERT  INTO carrera
VALUES (3, 'Fisica', 'LF', 10)

INSERT  INTO carrera
VALUES (4, 'Matematicas', 'LM', 10)

SELECT * FROM carrera;

ALTER TABLE alumno_materia MODIFY COLUMN calificaciones DECIMAL(4,2) NULL;

INSERT  INTO profesor
VALUES (1, 'Gignac', 'Messie', '8180001000', 'Grupo-1')

INSERT  INTO profesor
VALUES (2, 'Paulo', 'Dybala', '8181002000', 'Grupo-2')

INSERT  INTO profesor
VALUES (3, 'Cristiano', 'Ronaldo', '7777777777', 'Grupo-3')

INSERT  INTO profesor
VALUES (4, 'Angel', 'Correa', '8187007000', 'Grupo-4')

system cls;

INSERT  INTO alumno
VALUES (1, 'Luis', 'Velazquez', '10-04-06', 1, 1)

INSERT  INTO alumno
VALUES (2, 'Liliana', 'Velazquez', '11-03-06', 2, 1)

INSERT  INTO alumno
VALUES (3, 'Melany', 'Sanchez', '12-05-06', 3, 4)

INSERT  INTO alumno
VALUES (4, 'Luka', 'Moreno', '01-11-01', 3, 3)

INSERT  INTO alumno
VALUES (5, 'Peso', 'Pluma', '15-02-07', 4, 2)

system cls;

INSERT  INTO alumno_materia
VALUES (10.00,1,1)
INSERT  INTO alumno_materia
VALUES (10.00,2,1)
INSERT  INTO alumno_materia
VALUES (10.00,3,1)
INSERT  INTO alumno_materia
VALUES (10.00,3,2)
INSERT  INTO alumno_materia
VALUES (10.00,4,2)
INSERT  INTO alumno_materia
VALUES (10.00,5,2)
INSERT  INTO alumno_materia
VALUES (0,1,3)
INSERT  INTO alumno_materia
VALUES (10.00,1,3)
INSERT  INTO alumno_materia
VALUES (10.00,3,3)
INSERT  INTO alumno_materia
VALUES (NULL,5,4)
INSERT  INTO alumno_materia
VALUES (NULL,2,4)
INSERT  INTO alumno_materia
VALUES (NULL,4,4)
INSERT  INTO alumno_materia
VALUES (10.00,5,5)
INSERT  INTO alumno_materia
VALUES (90.00,1,5)
INSERT  INTO alumno_materia
VALUES (97.00,4,5)

INSERT  INTO profesor_materia
VALUES (1,1)
INSERT  INTO profesor_materia
VALUES (2,1)
INSERT  INTO profesor_materia
VALUES (3,1)
INSERT  INTO profesor_materia
VALUES (3,2)
INSERT  INTO profesor_materia
VALUES (4,2)
INSERT  INTO profesor_materia
VALUES (5,2)
INSERT  INTO profesor_materia
VALUES (1,3)
INSERT  INTO profesor_materia
VALUES (3,3)
INSERT  INTO profesor_materia
VALUES (5,3)
INSERT  INTO profesor_materia
VALUES (2,4)
INSERT  INTO profesor_materia
VALUES (3,4)
INSERT  INTO profesor_materia
VALUES (4,4)

SELECT * FROM profesor_materia;

system cls;