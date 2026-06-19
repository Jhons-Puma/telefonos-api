package com.jhons.controller;

import com.jhons.dto.CelularResponse;
import com.jhons.dto.CreateCelularRequest;
import com.jhons.dto.UpdateCelularRequest;
import com.jhons.service.CelularService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controlador REST para la gestión de celulares.
 * Base path: /api/v1/celulares
 */
@RestController
@RequestMapping("/api/v1/celulares")
public class CelularController {

    private final CelularService celularService;

    public CelularController(CelularService celularService) {
        this.celularService = celularService;
    }

    /**
     * GET /api/v1/celulares — Listar todos los celulares.
     */
    @GetMapping
    public ResponseEntity<List<CelularResponse>> findAll() {
        return ResponseEntity.ok(celularService.findAll());
    }

    /**
     * GET /api/v1/celulares/{id} — Obtener un celular por su ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<CelularResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(celularService.findById(id));
    }

    /**
     * GET /api/v1/celulares/marca/{marcaId} — Listar celulares por marca.
     */
    @GetMapping("/marca/{marcaId}")
    public ResponseEntity<List<CelularResponse>> findByMarcaId(@PathVariable Long marcaId) {
        return ResponseEntity.ok(celularService.findByMarcaId(marcaId));
    }

    /**
     * POST /api/v1/celulares — Crear un nuevo celular.
     */
    @PostMapping
    public ResponseEntity<CelularResponse> create(@Valid @RequestBody CreateCelularRequest request) {
        CelularResponse created = celularService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * PUT /api/v1/celulares/{id} — Actualizar un celular existente.
     */
    @PutMapping("/{id}")
    public ResponseEntity<CelularResponse> update(@PathVariable Long id,
                                                  @Valid @RequestBody UpdateCelularRequest request) {
        return ResponseEntity.ok(celularService.update(id, request));
    }

    /**
     * DELETE /api/v1/celulares/{id} — Eliminar un celular.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        celularService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
