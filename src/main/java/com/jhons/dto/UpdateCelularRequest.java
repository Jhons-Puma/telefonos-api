package com.jhons.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * DTO de entrada para actualizar un celular existente.
 */
public record UpdateCelularRequest(

        @NotBlank(message = "El modelo es obligatorio")
        @Size(max = 150, message = "El modelo no puede exceder 150 caracteres")
        String modelo,

        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "0.0", message = "El precio no puede ser negativo")
        BigDecimal precio,

        @NotBlank(message = "El color es obligatorio")
        @Size(max = 50, message = "El color no puede exceder 50 caracteres")
        String color,

        @NotNull(message = "El almacenamiento es obligatorio")
        @Min(value = 1, message = "El almacenamiento mínimo es 1 GB")
        Integer almacenamientoGb,

        @NotNull(message = "El estado disponible es obligatorio")
        Boolean disponible,

        @NotNull(message = "El ID de la marca es obligatorio")
        Long marcaId
) {
}
