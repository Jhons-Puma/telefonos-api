package com.jhons.repository;

import com.jhons.entities.Celular;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio de acceso a datos para la entidad Celular.
 * Spring Data JPA genera la implementación automáticamente.
 */
public interface CelularRepository extends JpaRepository<Celular, Long> {

    @Override
    @EntityGraph(attributePaths = {"marca"})
    List<Celular> findAll();

    @Override
    @EntityGraph(attributePaths = {"marca"})
    Optional<Celular> findById(Long id);

    /**
     * Busca todos los celulares que pertenecen a una marca específica.
     *
     * @param marcaId ID de la marca
     * @return lista de celulares de esa marca
     */
    @EntityGraph(attributePaths = {"marca"})
    List<Celular> findByMarcaId(Long marcaId);
}
