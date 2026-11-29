package com.NutriVida.bd.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Servicio — representa un plan nutricional en la base de datos.
 *
 * Hibernate mapea esta clase a la tabla "servicio" en MySQL.
 * Cada campo de la clase corresponde a una columna de la tabla.
 *
 * Lo usa el frontend en:
 * - /productos → catálogo de planes (GET /servicios)
 * - /admin → Panel para crear, editar y eliminar planes (POST/PUT/DELETE /servicios)
 */
@NoArgsConstructor  // Lombok genera constructor vacío — lo necesita JPA
@AllArgsConstructor // Lombok genera constructor con todos los campos
@Data               // Lombok genera getters, setters, equals, hashCode y toString
@Entity             // le dice a Hibernate que esta clase es una tabla de la BD
@Table(name = "servicio") // nombre exacto de la tabla en MySQL
public class Servicio {

    @Id // clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT en MySQL
    private Long id_servicio;

    @Column(name = "nombre", nullable = false) // columna NOT NULL en la tabla
    private String nombre;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "precio")
    private Double precio;
}
