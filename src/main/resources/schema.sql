CREATE TABLE IF NOT EXISTS sucursales
(
    id     BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(255) NOT NULL

);

CREATE TABLE IF NOT EXISTS cajeros
(
    id          BIGINT PRIMARY KEY AUTO_INCREMENT,
    numero      VARCHAR(255) NOT NULL UNIQUE ,
    id_sucursal BIGINT       NOT NULL,
    FOREIGN KEY (id_sucursal) REFERENCES sucursales (id)
);

CREATE TABLE IF NOT EXISTS efectivo
(
    id           BIGINT PRIMARY KEY AUTO_INCREMENT,
    denominacion DOUBLE NOT NULL,
    cantidad     INT    NOT NULL DEFAULT 0,
    tipo         VARCHAR(50),
    id_cajero    BIGINT NOT NULL,
    FOREIGN KEY (id_cajero) REFERENCES cajeros (id),
    UNIQUE KEY unique_denomination_cajero (denominacion, id_cajero)
);


