DELETE FROM servicio WHERE nombre IN ('Consulta Inicial', 'Plan Alimentario', 'Seguimiento Mensual');

INSERT INTO servicio (nombre, descripcion, precio) VALUES
('Pérdida de Peso', 'Evaluación nutricional completa con pauta alimentaria personalizada y medición de pliegues cutáneos para alcanzar tu peso ideal de forma saludable.', 25000),
('Control Metabólico', 'Plan orientado al manejo de enfermedades metabólicas como diabetes, hipertensión o colesterol alto, con seguimiento continuo y ajustes periódicos.', 30000),
('Nutrición Deportiva', 'Diseñado para deportistas que buscan mejorar su rendimiento, optimizar la recuperación muscular y alcanzar su composición corporal ideal.', 28000),
('Nutrición Gestacional', 'Acompañamiento nutricional durante el embarazo y lactancia para asegurar el bienestar de la madre y el desarrollo óptimo del bebé.', 40000),
('Plan Adulto Mayor', 'Alimentación adaptada a las necesidades del adulto mayor, favoreciendo la masa muscular, la salud ósea y la calidad de vida en esta etapa.', 35000),
('Trastornos de la Conducta Alimentaria', 'Abordaje especializado y empático para personas con anorexia, bulimia u otros TCA, trabajando en conjunto con un equipo multidisciplinario.', 35000);
