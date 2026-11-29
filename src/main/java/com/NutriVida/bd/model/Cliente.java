package com.NutriVida.bd.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Cliente — representa un paciente de la clínica en la base de datos.
 *
 * Hibernate mapea esta clase a la tabla "cliente" en MySQL.
 *
 * Un cliente puede tener un profesional asignado (nutricionista).
 * La relación se guarda como id_profesional (clave foránea FK).
 *
 * Lo usa el frontend en:
 * - /admin → Panel pestaña Clientes (GET/POST/PUT/DELETE /clientes)
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT
    private Long id_cliente;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "apellido", nullable = false)
    private String apellido;

    @Column(name = "email", nullable = false)
    private String email;

    // Clave foránea — referencia al id_profesional de la tabla profesional
    // Si es null, el cliente no tiene profesional asignado
    @Column(name = "id_profesional")
    private Long id_profesional;
}
