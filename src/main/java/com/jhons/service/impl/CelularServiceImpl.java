package com.jhons.service.impl;

import com.jhons.dto.CelularResponse;
import com.jhons.dto.CreateCelularRequest;
import com.jhons.dto.UpdateCelularRequest;
import com.jhons.entities.Celular;
import com.jhons.entities.Marca;
import com.jhons.exception.ResourceNotFoundException;
import com.jhons.mapper.CelularMapper;
import com.jhons.repository.CelularRepository;
import com.jhons.repository.MarcaRepository;
import com.jhons.service.CelularService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementación de las operaciones de negocio para Celular.
 * Depende de MarcaRepository para resolver la marca asociada.
 */
@Service
public class CelularServiceImpl implements CelularService {

    private final CelularRepository celularRepository;
    private final MarcaRepository marcaRepository;

    public CelularServiceImpl(CelularRepository celularRepository,
                              MarcaRepository marcaRepository) {
        this.celularRepository = celularRepository;
        this.marcaRepository = marcaRepository;
    }

    @Override
    public List<CelularResponse> findAll() {
        return celularRepository.findAll().stream()
                .map(CelularMapper::toResponse)
                .toList();
    }

    @Override
    public CelularResponse findById(Long id) {
        Celular celular = celularRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Celular con ID " + id + " no encontrado"
                ));
        return CelularMapper.toResponse(celular);
    }

    @Override
    public List<CelularResponse> findByMarcaId(Long marcaId) {
        return celularRepository.findByMarcaId(marcaId).stream()
                .map(CelularMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public CelularResponse create(CreateCelularRequest request) {
        Marca marca = findMarcaById(request.marcaId());

        Celular celular = CelularMapper.toEntity(request, marca);
        Celular savedCelular = celularRepository.save(celular);
        return CelularMapper.toResponse(savedCelular);
    }

    @Override
    @Transactional
    public CelularResponse update(Long id, UpdateCelularRequest request) {
        Celular celular = celularRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Celular con ID " + id + " no encontrado"
                ));

        Marca marca = findMarcaById(request.marcaId());

        celular.setModelo(request.modelo());
        celular.setPrecio(request.precio());
        celular.setColor(request.color());
        celular.setAlmacenamientoGb(request.almacenamientoGb());
        celular.setDisponible(request.disponible());
        celular.setMarca(marca);

        Celular updatedCelular = celularRepository.save(celular);
        return CelularMapper.toResponse(updatedCelular);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Celular celular = celularRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Celular con ID " + id + " no encontrado"
                ));
        celularRepository.delete(celular);
    }

    /**
     * Método privado auxiliar para buscar una marca por ID.
     * Lanza ResourceNotFoundException si no existe.
     */
    private Marca findMarcaById(Long marcaId) {
        return marcaRepository.findById(marcaId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Marca con ID " + marcaId + " no encontrada"
                ));
    }
}
