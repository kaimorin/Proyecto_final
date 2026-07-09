CREATE TABLE calificaciones (
    id BIGINT AUTO_INCREMENT PRIMARY KEY not null auto_increment,
    nota DOUBLE NOT NULL,
    comentario VARCHAR(255) NULL, 
    id_estudiante BINARY(16) NOT NULL,
    materia VARCHAR(255) NOT NULL,
    id_profesor BINARY(16) NOT NULL,
    fecha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);