package com.practica.practica.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoriaRequest(

    @NotBlank(message = "El nombre es obligatorio") 
    @Size(max = 100, message = "El maximo son 100 caracteres")
    String nombre,

    @Size(max = 200, message = "El máximo son 200 caracteres")
    String descripcion,

    Boolean activo

) {

}
