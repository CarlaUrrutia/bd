package com.NutriVida.bd.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Profesional — representa un nutricionista de la clínica en la base de datos.
 *
 * Hibernate mapea esta clase a la tabla "profesional" en MySQL.
 *
 * Lo usa el frontend en:
 * - /admin → Panel pestaña Profesionales (GET/POST/PUT/DELETE /profesionales)
 * - PanelClientes.jsx → aparece en el select "Profesional asignado"
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "profesional")
public class Profesional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT
    private Long id_profesional;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "apellido", nullable = false)
    private String apellido;

    @Column(name = "especialidad", nullable = false)
    private String especialidad;

    @Column(name = "email", nullable = false)
    private String email;
}
