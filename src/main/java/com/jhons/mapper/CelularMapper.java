package com.jhons.mapper;

import com.jhons.dto.CelularResponse;
import com.jhons.dto.CreateCelularRequest;
import com.jhons.entities.Celular;
import com.jhons.entities.Marca;

/**
 * Clase utilitaria para convertir entre la entidad Celular y sus DTOs.
 * Usa métodos estáticos para evitar instanciación innecesaria.
 */
public class CelularMapper {

    // Constructor privado para prevenir instanciación
    private CelularMapper() {
    }

    /**
     * Convierte un DTO de creación a una entidad Celular.
     * Requiere la entidad Marca ya resuelta desde la base de datos.
     *
     * @param request datos de entrada validados
     * @param marca   entidad Marca asociada (obtenida previamente del service)
     * @return entidad Celular lista para persistir
     */
    public static Celular toEntity(CreateCelularRequest request, Marca marca) {
        return Celular.builder()
                .modelo(request.modelo())
                .precio(request.precio())
                .color(request.color())
                .almacenamientoGb(request.almacenamientoGb())
                .marca(marca)
                .build();
    }

    /**
     * Convierte una entidad Celular a un DTO de respuesta.
     * Incluye la marca anidada usando MarcaMapper.
     *
     * @param celular entidad persistida
     * @return DTO con los datos a exponer en la API
     */
    public static CelularResponse toResponse(Celular celular) {
        return new CelularResponse(
                celular.getId(),
                celular.getModelo(),
                celular.getPrecio(),
                celular.getColor(),
                celular.getAlmacenamientoGb(),
                celular.getDisponible(),
                MarcaMapper.toResponse(celular.getMarca()),
                celular.getCreatedAt()
        );
    }
}
