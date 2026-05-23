CREATE DATABASE tallerjdbc;

DROP TABLE IF EXISTS vehiculos;

CREATE TABLE vehiculos(
    placa VARCHAR(10) PRIMARY KEY,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    anio INT NOT NULL,
    precio NUMERIC(10,2) NOT NULL,
    color VARCHAR(30),
    disponible BOOLEAN NOT NULL
);
--Tabla modificada
ALTER TABLE vehiculos
ADD kilometraje INT;
--Select
SELECT * FROM vehiculos;