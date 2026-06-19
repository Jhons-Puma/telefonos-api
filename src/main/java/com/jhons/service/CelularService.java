package com.jhons.service;

import com.jhons.dto.CelularResponse;
import com.jhons.dto.CreateCelularRequest;
import com.jhons.dto.UpdateCelularRequest;

import java.util.List;

/**
 * Interfaz que define las operaciones de negocio para Celular.
 */
public interface CelularService {

    List<CelularResponse> findAll();

    CelularResponse findById(Long id);

    List<CelularResponse> findByMarcaId(Long marcaId);

    CelularResponse create(CreateCelularRequest request);

    CelularResponse update(Long id, UpdateCelularRequest request);

    void delete(Long id);
}
