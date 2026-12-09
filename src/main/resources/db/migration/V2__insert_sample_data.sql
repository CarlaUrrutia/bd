INSERT INTO profesional (nombre, apellido, especialidad, email) VALUES
('Ana',    'García',    'Nutrición Clínica',    'ana.garcia@nutrivida.com'),
('Carlos', 'Martínez',  'Nutrición Deportiva',  'carlos.martinez@nutrivida.com'),
('Laura',  'Rodríguez', 'Nutrición Pediátrica', 'laura.rodriguez@nutrivida.com');

INSERT INTO cliente (nombre, apellido, email, id_profesional) VALUES
('Juan',  'Pérez',   'juan.perez@gmail.com',   1),
('María', 'López',   'maria.lopez@gmail.com',  2),
('Pedro', 'Sánchez', 'pedro.sanchez@gmail.com', 1);

INSERT INTO servicio (nombre, descripcion, precio) VALUES
('Consulta Inicial',      'Primera consulta de evaluación nutricional',    2500.00),
('Plan Alimentario',      'Elaboración de plan alimentario personalizado', 3500.00),
('Seguimiento Mensual',   'Control y ajuste del plan cada mes',            1800.00);
