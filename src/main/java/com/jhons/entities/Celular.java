package com.jhons.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Entidad JPA que representa un celular/teléfono móvil.
 * Cada celular pertenece a una única marca (relación ManyToOne).
 */
@Entity
@Table(name = "celular")
@Getter
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
public class Celular extends Auditable {

    @Setter
    @Column(name = "modelo", nullable = false, length = 150)
    private String modelo;

    @Setter
    @Column(name = "precio", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Setter
    @Column(name = "color", nullable = false, length = 50)
    private String color;

    @Setter
    @Column(name = "almacenamiento_gb", nullable = false)
    private Integer almacenamientoGb;

    @Setter
    @Builder.Default
    @Column(name = "disponible", nullable = false)
    private Boolean disponible = true;

    @Setter
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "marca_id", nullable = false)
    private Marca marca;
}
