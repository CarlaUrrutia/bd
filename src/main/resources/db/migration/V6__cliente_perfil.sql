ALTER TABLE cliente
    ADD COLUMN username VARCHAR(50) NULL,
    ADD COLUMN rut VARCHAR(20) NULL,
    ADD COLUMN fecha_nacimiento VARCHAR(20) NULL,
    ADD COLUMN objetivo VARCHAR(50) NULL,
    ADD CONSTRAINT uq_cliente_username UNIQUE (username);

UPDATE cliente SET username = 'juan',  rut = '18456789-2', email = 'juan.perez@gmail.com'    WHERE email IN ('juan.perez@mail.com', 'juan.perez@gmail.com');
UPDATE cliente SET username = 'maria', rut = '19234567-8', email = 'maria.lopez@gmail.com'   WHERE email IN ('maria.lopez@mail.com', 'maria.lopez@gmail.com');
UPDATE cliente SET username = 'pedro', rut = '17654321-K', email = 'pedro.sanchez@gmail.com' WHERE email IN ('pedro.sanchez@mail.com', 'pedro.sanchez@gmail.com');
