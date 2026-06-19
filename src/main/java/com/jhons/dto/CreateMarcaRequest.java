package com.jhons.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO de entrada para crear una nueva marca.
 */
public record CreateMarcaRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
        String nombre,

        @NotBlank(message = "El país de origen es obligatorio")
        @Size(max = 100, message = "El país de origen no puede exceder 100 caracteres")
        String paisOrigen
) {
}
