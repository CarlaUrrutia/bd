package com.NutriVida.bd.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Orden — representa una compra realizada desde el carrito.
 *
 * Hibernate mapea esta clase a la tabla "orden" en MySQL.
 * Cuando el usuario hace click en "Finalizar Compra" en Carrito.jsx,
 * se crea un registro en esta tabla y uno por cada plan en orden_detalle.
 *
 * Lo usa el frontend en:
 * - Carrito.jsx → POST /ordenes (crear orden)
 * - MiPerfil.jsx → GET /ordenes/mias (ver historial)
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "orden")
public class Orden {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT
    private Long id;

    @Column(name = "username", nullable = false)
    private String username; // username del usuario que hizo la compra (del token JWT)

    @Column(name = "fecha")
    private LocalDateTime fecha; // fecha y hora de la compra

    @Column(name = "total")
    private Double total; // suma total de todos los planes comprados

    // Relación uno a muchos con OrdenDetalle
    // CascadeType.ALL → al guardar la orden, guarda los detalles automáticamente
    // orphanRemoval → si se elimina un detalle de la lista, se elimina de la BD
    @OneToMany(mappedBy = "orden", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<OrdenDetalle> detalles; // lista de planes incluidos en esta orden
}
