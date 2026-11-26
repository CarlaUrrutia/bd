CREATE TABLE orden (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    fecha DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    total DOUBLE NOT NULL
);

CREATE TABLE orden_detalle (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_orden BIGINT NOT NULL,
    id_servicio BIGINT NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DOUBLE NOT NULL,
    CONSTRAINT fk_orden_detalle_orden FOREIGN KEY (id_orden) REFERENCES orden(id),
    CONSTRAINT fk_orden_detalle_servicio FOREIGN KEY (id_servicio) REFERENCES servicio(id_servicio)
);
