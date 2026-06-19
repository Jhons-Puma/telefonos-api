package com.jhons.mapper;

import com.jhons.dto.CreateMarcaRequest;
import com.jhons.dto.MarcaResponse;
import com.jhons.entities.Marca;

/**
 * Clase utilitaria para convertir entre la entidad Marca y sus DTOs.
 * Usa métodos estáticos para evitar instanciación innecesaria.
 */
public class MarcaMapper {

    // Constructor privado para prevenir instanciación
    private MarcaMapper() {
    }

    /**
     * Convierte un DTO de creación a una entidad Marca.
     *
     * @param request datos de entrada validados
     * @return entidad Marca lista para persistir
     */
    public static Marca toEntity(CreateMarcaRequest request) {
        return Marca.builder()
                .nombre(request.nombre())
                .paisOrigen(request.paisOrigen())
                .build();
    }

    /**
     * Convierte una entidad Marca a un DTO de respuesta.
     *
     * @param marca entidad persistida
     * @return DTO con los datos a exponer en la API
     */
    public static MarcaResponse toResponse(Marca marca) {
        return new MarcaResponse(
                marca.getId(),
                marca.getNombre(),
                marca.getPaisOrigen(),
                marca.getActiva(),
                marca.getCreatedAt()
        );
    }
}
