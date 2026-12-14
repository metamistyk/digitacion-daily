package com.practica.practica.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record ProductoRequest(
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El máximo son 100 caracteres")
    String nombre,

    @Size(max = 200, message = "El máximo son 200 caracteres")
    String descripcion,

    @NotNull(message = "El precio es obligatorio")
    @PositiveOrZero(message = "El precio no puede ser negativo")
    @Digits(integer = 10, fraction = 2, message = "Formato de precio inválido")
    BigDecimal precio,

    @NotNull(message = "El stock es obligatorio")
    @PositiveOrZero(message = "El stock no puede ser negativo")
    Integer stock,

    Boolean activo,

    @NotNull(message = "El id de la marca es obligatorio")
    @Positive(message = "El id debe ser mayor que 0")
    Long marcaId,

    @NotNull(message = "El id de la categoría es obligatorio")
    @Positive(message = "El id debe ser mayor que 0")
    Long categoriaId
) {

}
