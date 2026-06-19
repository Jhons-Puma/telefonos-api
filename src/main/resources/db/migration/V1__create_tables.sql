-- =============================================
-- V1: Creación de tablas MARCA y CELULAR
-- Base de datos: telefonos_db (PostgreSQL)
-- =============================================

-- Tabla: marca
CREATE TABLE marca (
    id              BIGSERIAL       PRIMARY KEY,
    nombre          VARCHAR(100)    NOT NULL UNIQUE,
    pais_origen     VARCHAR(100)    NOT NULL,
    activa          BOOLEAN         NOT NULL DEFAULT TRUE,
    created_at      TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Tabla: celular
CREATE TABLE celular (
    id                  BIGSERIAL       PRIMARY KEY,
    modelo              VARCHAR(150)    NOT NULL,
    precio              DECIMAL(10, 2)  NOT NULL CHECK (precio >= 0),
    color               VARCHAR(50)     NOT NULL,
    almacenamiento_gb   INTEGER         NOT NULL CHECK (almacenamiento_gb >= 1),
    disponible          BOOLEAN         NOT NULL DEFAULT TRUE,
    marca_id            BIGINT          NOT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_celular_marca FOREIGN KEY (marca_id)
        REFERENCES marca (id)
        ON DELETE RESTRICT
);

-- Índice para búsquedas frecuentes por marca
CREATE INDEX idx_celular_marca_id ON celular (marca_id);
