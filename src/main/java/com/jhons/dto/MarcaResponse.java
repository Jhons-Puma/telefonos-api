package com.jhons.dto;

import java.time.LocalDateTime;

/**
 * DTO de salida que representa una marca en las respuestas de la API.
 * No expone campos internos sensibles ni relaciones de la entidad.
 */
public record MarcaResponse(
        Long id,
        String nombre,
        String paisOrigen,
        Boolean activa,
        LocalDateTime createdAt
) {
}
