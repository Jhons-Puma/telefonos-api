package com.jhons.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO de salida que representa un celular en las respuestas de la API.
 * Incluye la marca anidada como MarcaResponse (no solo el marcaId).
 */
public record CelularResponse(
        Long id,
        String modelo,
        BigDecimal precio,
        String color,
        Integer almacenamientoGb,
        Boolean disponible,
        MarcaResponse marca,
        LocalDateTime createdAt
) {
}
