package com.NutriVida.bd.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * SecurityConfig — configuración central de seguridad del backend.
 *
 * Define qué endpoints son públicos, cuáles requieren login,
 * y cuáles son solo para administradores.
 *
 * También configura:
 * - CORS (para que el frontend pueda conectarse)
 * - JWT como mecanismo de autenticación (sin sesiones del servidor)
 * - BCrypt para encriptar contraseñas
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Filtro que intercepta cada petición y valida el token JWT
    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    /**
     * Define las reglas de seguridad para cada endpoint.
     * El orden importa: las reglas más específicas van primero.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Habilita CORS con la configuración de CorsConfig.java
            .cors(Customizer.withDefaults())

            // Deshabilita CSRF — no necesario en APIs REST con JWT
            .csrf(AbstractHttpConfigurer::disable)

            // Sin sesiones del servidor — cada petición se autentica con su token JWT
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            // Reglas de acceso por endpoint
            .authorizeHttpRequests(auth -> auth

                // Renovación de token JWT: requiere un token vigente válido
                .requestMatchers("/auth/refresh").authenticated()

                // Endpoints públicos — no requieren token
                .requestMatchers(
                    "/auth/**",          // login y registro
                    "/swagger-ui/**",    // documentación Swagger
                    "/swagger-ui.html",
                    "/api-docs/**",
                    "/v3/api-docs/**"
                ).permitAll()

                // Ver planes: público (el catálogo se muestra sin login)
                .requestMatchers(HttpMethod.GET, "/servicios/**").permitAll()

                // Ver clientes y profesionales:
                // - Cada cliente autenticado puede consultar/editar solo SU propio perfil
                .requestMatchers("/clientes/mi-perfil/**").hasAnyRole("USER", "ADMIN")

                // - Ver profesionales: requiere estar logueado (USER o ADMIN)
                .requestMatchers(HttpMethod.GET, "/profesionales/**")
                    .hasAnyRole("USER", "ADMIN")

                // - Listar/gestionar todos los clientes: solo ADMIN por privacidad
                .requestMatchers("/clientes/**").hasRole("ADMIN")

                // Órdenes: requiere estar logueado (USER o ADMIN)
                .requestMatchers("/ordenes/**").hasAnyRole("USER", "ADMIN")

                // Todo lo demás (POST/PUT/DELETE de servicios, clientes, profesionales):
                // solo ADMIN puede hacerlo
                .anyRequest().hasRole("ADMIN")
            )

            // Agrega el filtro JWT antes del filtro de autenticación por defecto
            // Así cada petición pasa primero por la validación del token
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    /**
     * Encriptador de contraseñas con BCrypt.
     * Se usa al registrar usuarios (encriptar) y al hacer login (verificar).
     * BCrypt genera un hash diferente cada vez, pero siempre puede verificarlo.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * AuthenticationManager — gestiona el proceso de autenticación.
     * Lo usa AuthController para verificar usuario y contraseña en el login.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
