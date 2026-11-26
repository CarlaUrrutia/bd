CREATE TABLE IF NOT EXISTS usuario (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    username      VARCHAR(50)  NOT NULL,
    email         VARCHAR(150) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    rol           VARCHAR(20)  NOT NULL DEFAULT 'USER',
    CONSTRAINT uq_usuario_username UNIQUE (username),
    CONSTRAINT uq_usuario_email    UNIQUE (email)
);

INSERT INTO usuario (username, email, password_hash, rol) VALUES
    ('admin', 'admin@nutrivida.cl', '$2a$10$ioPYDO3cWRxCTkKwQ9VThOGmlutLVFPOed9I5awHpExZgFWLLJ2mK', 'ADMIN'),
    ('user',  'user@nutrivida.cl',  '$2a$10$xxDNO0QUUjeBioGo7g4qWOmztEy9TFLjCyZgHHjYVLgndrVcENHvi', 'USER');
