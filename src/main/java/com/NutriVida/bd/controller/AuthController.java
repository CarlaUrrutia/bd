package com.NutriVida.bd.controller;

import com.NutriVida.bd.dto.AuthRequest;
import com.NutriVida.bd.dto.AuthResponse;
import com.NutriVida.bd.dto.RegistroRequest;
import com.NutriVida.bd.security.JwtUtil;
import com.NutriVida.bd.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * AuthController — maneja el login y registro de usuarios.
 *
 * Es el primer punto de contacto entre el frontend y la seguridad del backend.
 * Expone dos endpoints públicos (no requieren token):
 *   POST /auth/login    → el frontend envía usuario y contraseña, recibe un token JWT
 *   POST /auth/registro → el frontend envía los datos del nuevo usuario
 *
 * Estos endpoints están permitidos en SecurityConfig sin autenticación.
 */
@RestController
@RequestMapping("/auth") // todas las rutas de este controller empiezan con /auth
@Tag(name = "Autenticación", description = "Endpoints para login, registro y obtención de token JWT")
public class AuthController {

    // Gestiona la verificación de usuario y contraseña
    @Autowired
    private AuthenticationManager authenticationManager;

    // Genera el token JWT después de autenticar
    @Autowired
    private JwtUtil jwtUtil;

    // Servicio para crear nuevos usuarios en MySQL
    @Autowired
    private UsuarioService usuarioService;

    /**
     * Login — recibe usuario y contraseña, devuelve un token JWT.
     *
     * El frontend (Login.jsx) llama a este endpoint con:
     * POST /auth/login
     * Body: { "username": "admin", "password": "admin123" }
     *
     * Respuesta: { "token": "eyJ...", "username": "admin", "rol": "ADMIN" }
     * El frontend guarda esto en localStorage y usa el token en cada petición siguiente.
     */
    @PostMapping("/login")
    @Operation(summary = "Login", description = "Recibe usuario y contraseña, devuelve un token JWT y el rol del usuario")
    public AuthResponse login(@RequestBody AuthRequest request) {
        // 1. Verificar usuario y contraseña contra la BD (usa BCrypt para comparar)
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // 2. Generar el token JWT y extraer el rol del usuario
        String token = jwtUtil.generateToken(authentication.getName());
        String rol = extractRol(authentication);

        // 3. Devolver token, username y rol al frontend
        return new AuthResponse(token, authentication.getName(), rol);
    }

    /**
     * Renovación de token — emite un nuevo JWT válido por 24 horas para el usuario autenticado.
     */
    @PostMapping("/refresh")
    @Operation(summary = "Renovar token", description = "Genera un nuevo token JWT válido a partir de una sesión autenticada")
    public AuthResponse refresh(Authentication authentication) {
        String token = jwtUtil.generateToken(authentication.getName());
        return new AuthResponse(token, authentication.getName(), extractRol(authentication));
    }

    private String extractRol(Authentication authentication) {
        for (GrantedAuthority autoridad : authentication.getAuthorities()) {
            if (autoridad.getAuthority().startsWith("ROLE_")) {
                return autoridad.getAuthority().replace("ROLE_", "");
            }
        }
        return "";
    }

    /**
     * Registro — crea un nuevo usuario con rol USER.
     *
     * El frontend (Registro.jsx) llama a este endpoint después de validar el formulario.
     * POST /auth/registro
     * Body: { "username": "...", "email": "...", "password": "..." }
     *
     * La contraseña se encripta con BCrypt antes de guardarse en MySQL.
     * Si el username o email ya existe, devuelve un error 409 (conflicto).
     */
    @PostMapping("/registro")
    @Operation(summary = "Registro", description = "Registra un nuevo usuario con rol USER")
    public ResponseEntity<Map<String, String>> registro(@RequestBody RegistroRequest request) {
        try {
            // Crear el usuario y su ficha de cliente en MySQL con contraseña encriptada
            usuarioService.registrar(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("mensaje", "Usuario registrado exitosamente"));
        } catch (IllegalArgumentException e) {
            // Usuario o email ya registrado
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}
