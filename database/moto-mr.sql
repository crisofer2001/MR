-- ============================================================
-- MODELO ENTIDAD - RELACION: MOTO MR (version unificada)
-- Script de creacion de base de datos, tablas y datos de prueba
-- ATENCION: recrea las tablas; borra los datos que ya existan.
-- ============================================================

CREATE DATABASE IF NOT EXISTS moto_mr CHARACTER SET utf8mb4;
USE moto_mr;

DROP TABLE IF EXISTS CONTIENE;
DROP TABLE IF EXISTS VENTA;
DROP TABLE IF EXISTS PRODUCTO;
DROP TABLE IF EXISTS CLIENTE;
DROP TABLE IF EXISTS USUARIO;

-- ------------------------------------------------------------
-- Tabla: USUARIO (administrador o vendedor)
-- ------------------------------------------------------------
CREATE TABLE USUARIO (
    ID_Usuario   INT AUTO_INCREMENT PRIMARY KEY,
    Nombre       VARCHAR(100) NOT NULL,
    Correo       VARCHAR(150) NOT NULL UNIQUE,
    Contrasena   VARCHAR(255) NOT NULL,
    Rol          VARCHAR(20)  NOT NULL DEFAULT 'Vendedor'
);

-- ------------------------------------------------------------
-- Tabla: CLIENTE
-- ------------------------------------------------------------
CREATE TABLE CLIENTE (
    ID_Cliente   INT AUTO_INCREMENT PRIMARY KEY,
    Nombre       VARCHAR(100) NOT NULL,
    Documento    VARCHAR(20)  UNIQUE,
    Telefono     VARCHAR(20),
    Correo       VARCHAR(150)
);

-- ------------------------------------------------------------
-- Tabla: PRODUCTO (repuestos)
-- ------------------------------------------------------------
CREATE TABLE PRODUCTO (
    ID_Producto  INT AUTO_INCREMENT PRIMARY KEY,
    Codigo       VARCHAR(30)  NOT NULL UNIQUE,
    Nombre       VARCHAR(150) NOT NULL,
    Categoria    VARCHAR(50)  NOT NULL,
    Precio       DECIMAL(10,2) NOT NULL,
    Stock        INT NOT NULL DEFAULT 0
);

-- ------------------------------------------------------------
-- Tabla: VENTA (relaciones REALIZA con Usuario y Cliente)
-- ------------------------------------------------------------
CREATE TABLE VENTA (
    ID_Venta     INT AUTO_INCREMENT PRIMARY KEY,
    Fecha        DATE NOT NULL,
    Total        DECIMAL(10,2) NOT NULL,
    Metodo_Pago  VARCHAR(50) NOT NULL,
    ID_Usuario   INT NOT NULL,
    ID_Cliente   INT NOT NULL,
    CONSTRAINT fk_venta_usuario
        FOREIGN KEY (ID_Usuario) REFERENCES USUARIO(ID_Usuario),
    CONSTRAINT fk_venta_cliente
        FOREIGN KEY (ID_Cliente) REFERENCES CLIENTE(ID_Cliente)
);

-- ------------------------------------------------------------
-- Tabla: CONTIENE (intermedia Venta - Producto, relacion N:N)
-- ------------------------------------------------------------
CREATE TABLE CONTIENE (
    ID_Venta     INT NOT NULL,
    ID_Producto  INT NOT NULL,
    Cantidad     INT NOT NULL DEFAULT 1,
    PRIMARY KEY (ID_Venta, ID_Producto),
    CONSTRAINT fk_contiene_venta
        FOREIGN KEY (ID_Venta) REFERENCES VENTA(ID_Venta),
    CONSTRAINT fk_contiene_producto
        FOREIGN KEY (ID_Producto) REFERENCES PRODUCTO(ID_Producto)
);

-- ------------------------------------------------------------
-- Datos de prueba
-- ------------------------------------------------------------
INSERT INTO USUARIO (Nombre, Correo, Contrasena, Rol) VALUES
('Administrador', 'admin@motomr.co', SHA2('1234', 256), 'Administrador'),
('Vendedor', 'vendedor@motomr.co', SHA2('1234', 256), 'Vendedor');

INSERT INTO CLIENTE (Nombre, Documento, Telefono, Correo) VALUES
('Cliente de mostrador', '0', NULL, NULL),
('Carlos Ramirez', '1121000111', '3001112233', 'carlos@correo.com');

INSERT INTO PRODUCTO (Codigo, Nombre, Categoria, Precio, Stock) VALUES
('MR-001', 'Kit de arrastre 428', 'Transmision', 85000.00, 12),
('MR-002', 'Pastillas de freno delanteras', 'Frenos', 22000.00, 25),
('MR-003', 'Bujia NGK CR7HSA', 'Motor', 9500.00, 40),
('MR-004', 'Filtro de aceite', 'Motor', 12000.00, 30),
('MR-005', 'Aceite 20W-50 1 litro', 'Lubricantes', 28000.00, 3),
('MR-006', 'Cadena de transmision 428H', 'Transmision', 48000.00, 8),
('MR-007', 'Bombillo faro delantero', 'Electrico', 7000.00, 2),
('MR-008', 'Espejo retrovisor derecho', 'Accesorios', 18000.00, 10);
