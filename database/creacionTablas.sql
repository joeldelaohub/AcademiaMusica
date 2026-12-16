DROP DATABASE IF EXISTS academia_musica;
CREATE DATABASE academia_musica;

USE academia_musica;

CREATE TABLE estudiante(
	id INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(100) NOT NULL,
    correo VARCHAR(100) UNIQUE NOT NULL,
    fecha_inscripcion DATE NOT NULL,
    nivel ENUM('PRINCIPIANTE', 'INTERMEDIO', 'AVANZADO') NOT NULL,
    tipo ENUM('REGULAR', 'BECADO') NOT NULL,
    estado ENUM('ACTIVO', 'INACTIVO') NOT NULL
);

CREATE TABLE profesor (
	id INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) UNIQUE NOT NULL,
    tarifa_hora DECIMAL(10,2) NOT NULL,
    estado ENUM('ACTIVO', 'INACTIVO') NOT NULL,
    telefono VARCHAR(100) NOT NULL
);

CREATE TABLE instrumento (
	id INT AUTO_INCREMENT PRIMARY KEY NOT NULL,
    nombre VARCHAR(100) UNIQUE NOT NULL
);

CREATE TABLE instrumento_profesor (
	id_instrumento INT NOT NULL,
    id_profesor INT NOT NULL,
    
    PRIMARY KEY(id_instrumento, id_profesor),
    CONSTRAINT fk_ip_instrumento
		FOREIGN KEY (id_instrumento) REFERENCES instrumento(id),
	CONSTRAINT fk_ip_profesor
		FOREIGN KEY (id_profesor) REFERENCES profesor(id)
);

CREATE TABLE clase (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_estudiante INT NOT NULL,
    id_profesor INT NOT NULL,
    id_instrumento INT NOT NULL,
    fecha DATE NOT NULL,
    hora_inicio TIME NOT NULL,
    duracion INT NOT NULL,
    estado ENUM('PROGRAMADA', 'REALIZADA', 'CANCELADA') NOT NULL DEFAULT 'PROGRAMADA',
    fecha_cancelacion DATETIME,
    monto_cobrado DECIMAL(10,2),

    CONSTRAINT chk_clase_duracion
        CHECK (duracion IN (30, 45, 60)),
    CONSTRAINT chk_clase_cancelacion
        CHECK (estado = 'CANCELADA' OR fecha_cancelacion IS NULL),

    CONSTRAINT fk_clase_estudiante
        FOREIGN KEY (id_estudiante) REFERENCES estudiante(id),
    CONSTRAINT fk_clase_profesor
        FOREIGN KEY (id_profesor) REFERENCES profesor(id),
    CONSTRAINT fk_clase_instrumento
        FOREIGN KEY (id_instrumento) REFERENCES instrumento(id),

    INDEX idx_clase_profesor_fecha (id_profesor, fecha),
    INDEX idx_clase_estudiante_fecha (id_estudiante, fecha)
);

CREATE TABLE pago (
	id INT AUTO_INCREMENT PRIMARY KEY,
	id_estudiante INT NOT NULL,
    monto DECIMAL(10,2) NOT NULL,
    fecha DATE NOT NULL,
    metodo ENUM('EFECTIVO', 'TRANSFERENCIA') NOT NULL,
    concepto VARCHAR(255),
    
    CONSTRAINT chk_monto
		CHECK(monto > 0),
	CONSTRAINT fk_pago_estudiante
		FOREIGN KEY (id_estudiante) REFERENCES estudiante(id)
);