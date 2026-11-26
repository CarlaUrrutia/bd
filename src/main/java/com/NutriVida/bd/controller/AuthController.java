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

@RestController
@RequestMapping("/auth")
@Tag(name = "Autenticación", description = "Endpoints para login, registro y obtención de token JWT")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/login")
    @Operation(summary = "Login", description = "Recibe usuario y contraseña, devuelve un token JWT y el rol del usuario")
    public AuthResponse login(@RequestBody AuthRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        String token = jwtUtil.generateToken(authentication.getName());
        String rol = "";
        for (GrantedAuthority autoridad : authentication.getAuthorities()) {
            if (autoridad.getAuthority().startsWith("ROLE_")) {
                rol = autoridad.getAuthority().replace("ROLE_", "");
            }
        }
        return new AuthResponse(token, authentication.getName(), rol);
    }

    @PostMapping("/registro")
    @Operation(summary = "Registro", description = "Registra un nuevo usuario con rol USER")
    public ResponseEntity<Map<String, String>> registro(@RequestBody RegistroRequest request) {
        try {
            usuarioService.registrar(request.getUsername(), request.getEmail(), request.getPassword());
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("mensaje", "Usuario registrado exitosamente"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}
