package com.practica.practica.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MarcaRequest(
    @NotBlank(message = "El nombre es obligatorio") @Size(max = 100, message = "100 caracteres maximo") 
    String nombre,

    Boolean activo
) {

}
