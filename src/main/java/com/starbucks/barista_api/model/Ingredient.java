package com.starbucks.barista_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "ingredients")
public class Ingredient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Double stock;

    @Column(nullable = false)
    private String unit; // kg, L, piezas

    @Column(nullable = false)
    private Double minStock; // alerta de stock bajo

    private String category; // Lácteos, Jarabes, Granos, etc.
}