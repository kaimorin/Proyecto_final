CREATE TABLE leccionario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY not null auto_increment, 
    titulo VARCHAR(255) NOT NULL,
    descripcion VARCHAR(255) NOT NULL,
    fecha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP, 
    curso VARCHAR(255) NOT NULL,
    estado VARCHAR(100) NOT NULL,
    id_usuario BINARY(16) NOT NULL 
);