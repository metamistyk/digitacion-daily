package com.practica.practica.dto;

import java.math.BigDecimal;

public record ProductoResponse(
    Long id,
    String nombre,
    String descripcion,
    BigDecimal precio,
    Integer stock,
    Boolean activo,
    MarcaResponse marca,
    CategoriaResponse categoria
) {

}
