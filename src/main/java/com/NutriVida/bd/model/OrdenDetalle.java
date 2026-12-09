package com.NutriVida.bd.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * OrdenDetalle — representa cada plan dentro de una orden de compra.
 *
 * Hibernate mapea esta clase a la tabla "orden_detalle" en MySQL.
 * Por cada plan que el usuario agrega al carrito, se crea un registro aquí.
 *
 * Ejemplo: si el usuario compra 2 planes distintos, se crea:
 * - 1 registro en tabla "orden" (cabecera con el total)
 * - 2 registros en tabla "orden_detalle" (uno por cada plan)
 *
 * Se guarda automáticamente junto con la Orden gracias a CascadeType.ALL.
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "orden_detalle")
public class OrdenDetalle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT
    private Long id;

    // Relación muchos a uno con Orden
    // Muchos detalles pueden pertenecer a una sola orden
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "id_orden") // columna FK en la tabla orden_detalle
    private Orden orden;

    @Column(name = "id_servicio")
    private Long idServicio; // ID del plan nutricional comprado (FK a tabla servicio)

    @Column(name = "cantidad")
    private Integer cantidad; // cuántas unidades del plan se compraron

    @Column(name = "precio_unitario")
    private Double precioUnitario; // precio del plan al momento de la compra
}
