package com.jhons.repository;

import com.jhons.entities.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio de acceso a datos para la entidad Marca.
 * Spring Data JPA genera la implementación automáticamente en tiempo de ejecución.
 */
public interface MarcaRepository extends JpaRepository<Marca, Long> {

    /**
     * Verifica si existe una marca con el nombre dado (sin importar mayúsculas/minúsculas).
     * Se usa para validar duplicados antes de crear o actualizar.
     */
    boolean existsByNombreIgnoreCase(String nombre);
}
