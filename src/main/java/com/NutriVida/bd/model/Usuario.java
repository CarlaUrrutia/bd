package com.NutriVida.bd.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Usuario — representa una cuenta de acceso al sistema.
 *
 * Hibernate mapea esta clase a la tabla "usuario" en MySQL.
 * Se usa para autenticación con JWT.
 *
 * Roles posibles:
 * - "ADMIN" → accede al Panel, puede hacer CRUD completo
 * - "USER"  → puede ver catálogo, comprar y ver su perfil
 *
 * Las contraseñas NUNCA se guardan en texto plano —
 * se encriptan con BCrypt antes de guardarlas (ver DataSeeder y UsuarioService).
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(
    name = "usuario",
    uniqueConstraints = {
        @UniqueConstraint(name = "uq_usuario_username", columnNames = "username"),
        @UniqueConstraint(name = "uq_usuario_email",    columnNames = "email")
    }
)
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT
    private Long id;

    @Column(name = "username", nullable = false, length = 50)
    private String username; // nombre con el que inicia sesión

    @Column(name = "email", nullable = false, length = 150)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash; // contraseña encriptada con BCrypt

    @Column(name = "rol", nullable = false, length = 20)
    private String rol; // "ADMIN" o "USER"
}
