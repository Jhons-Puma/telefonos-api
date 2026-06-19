package com.jhons.service;

import com.jhons.dto.CreateMarcaRequest;
import com.jhons.dto.MarcaResponse;
import com.jhons.dto.UpdateMarcaRequest;

import java.util.List;

/**
 * Interfaz que define las operaciones de negocio para Marca.
 * Permite desacoplar el controller de la implementación concreta.
 */
public interface MarcaService {

    List<MarcaResponse> findAll();

    MarcaResponse findById(Long id);

    MarcaResponse create(CreateMarcaRequest request);

    MarcaResponse update(Long id, UpdateMarcaRequest request);

    void delete(Long id);
}
