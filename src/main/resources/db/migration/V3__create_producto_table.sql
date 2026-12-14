CREATE TABLE producto(
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre          VARCHAR(100) NOT NULL,
    descripcion     VARCHAR(200),
    precio          NUMERIC(12, 2) NOT NULL CHECK (precio >= 0),
    stock           INTEGER CHECK(stock >= 0) NOT NULL,
    activo          BOOLEAN NOT NULL DEFAULT TRUE,
    marca_id        BIGINT NOT NULL REFERENCES marca(id),
    categoria_id    BIGINT NOT NULL REFERENCES categoria(id) 
);