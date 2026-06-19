package com.jhons.controller;

import com.jhons.dto.CreateMarcaRequest;
import com.jhons.dto.MarcaResponse;
import com.jhons.dto.UpdateMarcaRequest;
import com.jhons.service.MarcaService;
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
 * Controlador REST para la gestión de marcas de celulares.
 * Base path: /api/v1/marcas
 */
@RestController
@RequestMapping("/api/v1/marcas")
public class MarcaController {

    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    /**
     * GET /api/v1/marcas — Listar todas las marcas.
     */
    @GetMapping
    public ResponseEntity<List<MarcaResponse>> findAll() {
        return ResponseEntity.ok(marcaService.findAll());
    }

    /**
     * GET /api/v1/marcas/{id} — Obtener una marca por su ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MarcaResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(marcaService.findById(id));
    }

    /**
     * POST /api/v1/marcas — Crear una nueva marca.
     */
    @PostMapping
    public ResponseEntity<MarcaResponse> create(@Valid @RequestBody CreateMarcaRequest request) {
        MarcaResponse created = marcaService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * PUT /api/v1/marcas/{id} — Actualizar una marca existente.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MarcaResponse> update(@PathVariable Long id,
                                                @Valid @RequestBody UpdateMarcaRequest request) {
        return ResponseEntity.ok(marcaService.update(id, request));
    }

    /**
     * DELETE /api/v1/marcas/{id} — Eliminar una marca.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        marcaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
