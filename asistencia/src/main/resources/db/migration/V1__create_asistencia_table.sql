CREATE TABLE asistencia (
    id BIGINT AUTO_INCREMENT PRIMARY KEY not null auto_increment,
    id_alumno BINARY(16) NOT NULL,
    id_profesor BINARY(16) NOT NULL,
    materia VARCHAR(255) NOT NULL,
    fecha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    ausente BOOLEAN NOT NULL
);