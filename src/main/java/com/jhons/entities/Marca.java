package com.jhons.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad JPA que representa una marca de celulares.
 * Ejemplo: Samsung, Apple, Xiaomi.
 */
@Entity
@Table(name = "marca")
@Getter
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
public class Marca extends Auditable {

    @Setter
    @Column(name = "nombre", nullable = false, unique = true, length = 100)
    private String nombre;

    @Setter
    @Column(name = "pais_origen", nullable = false, length = 100)
    private String paisOrigen;

    @Setter
    @Builder.Default
    @Column(name = "activa", nullable = false)
    private Boolean activa = true;
}
