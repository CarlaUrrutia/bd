CREATE TABLE IF NOT EXISTS profesional (
    id_profesional BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre         VARCHAR(100) NOT NULL,
    apellido       VARCHAR(100) NOT NULL,
    especialidad   VARCHAR(100) NOT NULL,
    email          VARCHAR(150) NOT NULL
);

CREATE TABLE IF NOT EXISTS cliente (
    id_cliente     BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre         VARCHAR(100) NOT NULL,
    apellido       VARCHAR(100) NOT NULL,
    email          VARCHAR(150) NOT NULL,
    id_profesional BIGINT,
    CONSTRAINT fk_cliente_profesional FOREIGN KEY (id_profesional) REFERENCES profesional(id_profesional)
);

CREATE TABLE IF NOT EXISTS servicio (
    id_servicio BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre      VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255),
    precio      DOUBLE
);
