package com.jhons.service.impl;

import com.jhons.dto.CreateMarcaRequest;
import com.jhons.dto.MarcaResponse;
import com.jhons.dto.UpdateMarcaRequest;
import com.jhons.entities.Marca;
import com.jhons.exception.DuplicateResourceException;
import com.jhons.exception.ResourceNotFoundException;
import com.jhons.mapper.MarcaMapper;
import com.jhons.repository.MarcaRepository;
import com.jhons.service.MarcaService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementación de las operaciones de negocio para Marca.
 * Contiene la lógica de validación, mapeo y persistencia.
 */
@Service
public class MarcaServiceImpl implements MarcaService {

    private final MarcaRepository marcaRepository;

    // Inyección de dependencias por constructor (no necesita @Autowired)
    public MarcaServiceImpl(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    @Override
    public List<MarcaResponse> findAll() {
        return marcaRepository.findAll().stream()
                .map(MarcaMapper::toResponse)
                .toList();
    }

    @Override
    public MarcaResponse findById(Long id) {
        Marca marca = marcaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Marca con ID " + id + " no encontrada"
                ));
        return MarcaMapper.toResponse(marca);
    }

    @Override
    @Transactional
    public MarcaResponse create(CreateMarcaRequest request) {
        // Validar que no exista otra marca con el mismo nombre
        if (marcaRepository.existsByNombreIgnoreCase(request.nombre())) {
            throw new DuplicateResourceException(
                    "Ya existe una marca con el nombre: " + request.nombre()
            );
        }

        Marca marca = MarcaMapper.toEntity(request);
        Marca savedMarca = marcaRepository.save(marca);
        return MarcaMapper.toResponse(savedMarca);
    }

    @Override
    @Transactional
    public MarcaResponse update(Long id, UpdateMarcaRequest request) {
        Marca marca = marcaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Marca con ID " + id + " no encontrada"
                ));

        // Validar duplicado solo si el nombre cambió
        if (!marca.getNombre().equalsIgnoreCase(request.nombre())
                && marcaRepository.existsByNombreIgnoreCase(request.nombre())) {
            throw new DuplicateResourceException(
                    "Ya existe una marca con el nombre: " + request.nombre()
            );
        }

        marca.setNombre(request.nombre());
        marca.setPaisOrigen(request.paisOrigen());
        marca.setActiva(request.activa());

        Marca updatedMarca = marcaRepository.save(marca);
        return MarcaMapper.toResponse(updatedMarca);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Marca marca = marcaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Marca con ID " + id + " no encontrada"
                ));
        marcaRepository.delete(marca);
    }
}
