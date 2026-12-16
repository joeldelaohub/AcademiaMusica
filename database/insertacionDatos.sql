INSERT INTO  instrumento (nombre) VALUES
('Piano'), ('Guitarra');

INSERT INTO estudiante (nombre, telefono, correo, fecha_inscripcion, tipo, estado)
VALUES
('Josue Alexander', '+504 7867-3456', 'alexjosue@gmail.com', CURDATE(), 'REGULAR', 'ACTIVO');

INSERT INTO pago (id_estudiante, monto, fecha, metodo)
VALUES (1, 500.00, '2026-12-13', 'EFECTIVO');

-- Falla porque el monto es menor que cero
-- INSERT INTO pago (id_estudiante, monto, fecha, metodo)
-- VALUES (1, -50, '2026-12-13', 'EFECTIVO');

-- falla porque no existe un estudiante con id 999
-- INSERT INTO pago (id_estudiante, monto, fecha, metodo)
-- VALUES (999, 100, '2026-12-13', 'EFECTIVO');

INSERT INTO profesor (nombre, correo, tarifa_hora, estado, telefono)
VALUES
('Roberto Bolaños', 'bolanios@gmail.com', 250, 'ACTIVO', '+504 7878-4983');

INSERT INTO clase (id_estudiante, id_profesor, id_instrumento, fecha, hora_inicio, duracion)
VALUES (1, 1, 1, '2026-12-20', '09:00:00', 60);

-- Falla
-- INSERT INTO clase (id_estudiante, id_profesor, id_instrumento, fecha, hora_inicio, duracion)
-- VALUES (1, 1, 1, '2026-12-20', '10:00:00', 50);

-- Falla
-- INSERT INTO clase (id_estudiante, id_profesor, id_instrumento, fecha, hora_inicio, duracion, fecha_cancelacion)
-- VALUES (1, 1, 1, '2026-12-20', '11:00:00', 60, NOW());

INSERT INTO profesor (nombre, correo, tarifa_hora, estado, telefono)
VALUES
('Manuel Cascada', 'cascada@gmail.com', 250, 'ACTIVO', '+504 9089-6756'),
('Maria Magdalena', 'magdalena@gmail.com', 250, 'ACTIVO', '+504 3382-2811');

INSERT INTO estudiante (nombre, telefono, correo, fecha_inscripcion, nivel, tipo, estado)
VALUES
('Antonio Ramirez', '+504 9089-7867', 'rami123@gmail.com', CURDATE(),'INTERMEDIO', 'REGULAR', 'ACTIVO'),
('Fabricio Moncada', '+504 8978-5645', 'monqui1233@gmail.com', CURDATE(), 'PRINCIPIANTE', 'BECADO', 'ACTIVO'),
('Maria Adelet', '+504 2345-5544', 'maria123@gmail.com', CURDATE(), 'AVANZADO', 'REGULAR', 'ACTIVO'),
('Rony Funez', '+504 2333-2211', 'funes123@gmail.com', CURDATE(), 'INTERMEDIO', 'REGULAR', 'ACTIVO');

INSERT INTO instrumento (nombre) 
VALUES ('Violin'), ('Canto');

INSERT INTO instrumento_profesor (id_instrumento, id_profesor)
VALUES
(1, 1),
(2, 3),
(3, 1),
(4, 2);

INSERT INTO instrumento_profesor (id_instrumento, id_profesor) VALUES (1, 3);

INSERT INTO clase (id_estudiante, id_profesor, id_instrumento, fecha, hora_inicio, duracion, estado, fecha_cancelacion)
VALUES
(2, 2, 3, '2026-12-12', '03:00:00', 30, 'REALIZADA', null),
(1, 3, 1, '2026-12-25', '03:00:00', 45, 'PROGRAMADA', null),
(4, 2, 3, '2026-12-23', '06:00:00', 45, 'CANCELADA', '2026-12-20'),
(5, 2, 3, '2026-12-26', '03:00:00', 30, 'CANCELADA', '2026-12-26'),
(3, 2, 4, '2026-12-27', '03:00:00', 30, 'PROGRAMADA', null),
(2, 3, 1, '2026-12-20', '09:00:00', 60, 'PROGRAMADA', null),
(2, 3, 1, '2026-12-20', '10:00:00', 60, 'PROGRAMADA', null);

INSERT INTO clase (id_estudiante, id_profesor, id_instrumento, fecha, hora_inicio, duracion, estado, monto_cobrado)
VALUES (3, 1, 1, '2026-12-10', '14:00:00', 45, 'REALIZADA', 112.50);

INSERT INTO clase (id_estudiante, id_profesor, id_instrumento, fecha, hora_inicio, duracion, estado, monto_cobrado)
VALUES
(1, 1, 1, '2026-11-02', '09:00:00', 60, 'REALIZADA', 300.00),
(1, 1, 1, '2026-11-09', '09:00:00', 60, 'REALIZADA', 300.00),
(1, 1, 1, '2026-11-16', '09:00:00', 60, 'REALIZADA', 300.00),
(1, 1, 1, '2026-11-23', '09:00:00', 60, 'REALIZADA', 300.00);

INSERT INTO pago (id_estudiante, monto, fecha, metodo, concepto)
VALUES
(1, 100.00, '2026-11-30', 'EFECTIVO', 'Abono'),
(2, 125.00, '2026-12-12', 'TRANSFERENCIA', 'Clase del 12 de diciembre'),
(3, 200.00, '2026-12-10', 'EFECTIVO', 'Pago adelantado'),
(4, 300.00, '2026-12-01', 'TRANSFERENCIA', 'Adelanto de mensualidad'),
(5, 30.00, '2026-12-27', 'EFECTIVO', NULL);