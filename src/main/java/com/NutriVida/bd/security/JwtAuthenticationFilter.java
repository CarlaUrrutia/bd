package com.NutriVida.bd.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * JwtAuthenticationFilter — intercepta TODAS las peticiones HTTP que llegan al backend.
 *
 * Funciona como un "guardia" que revisa cada petición antes de que llegue al Controller.
 * Si la petición trae un token JWT válido en el header Authorization, identifica al usuario
 * y le da acceso según su rol (USER o ADMIN).
 *
 * Flujo:
 * 1. Frontend envía petición con header: "Authorization: Bearer eyJ..."
 * 2. Este filtro extrae el token
 * 3. Valida el token con JwtUtil
 * 4. Si es válido, carga el usuario desde MySQL y lo registra en el contexto de seguridad
 * 5. Spring Security sabe quién es el usuario y qué puede hacer
 */
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    // OncePerRequestFilter garantiza que este filtro se ejecuta solo una vez por petición

    @Autowired
    private JwtUtil jwtUtil; // para validar y extraer datos del token

    @Autowired
    private UserDetailsServiceImpl userDetailsService; // para buscar el usuario en MySQL

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // 1. Leer el header "Authorization" de la petición HTTP
        String authHeader = request.getHeader("Authorization");

        // 2. Verificar que el header existe y empieza con "Bearer "
        if (authHeader != null && authHeader.startsWith("Bearer ")) {

            // 3. Extraer el token (quitar el prefijo "Bearer ")
            String token = authHeader.substring(7);

            try {
                // 4. Extraer el username del token
                String username = jwtUtil.extractUsername(token);

                // 5. Si hay username y aún no hay autenticación registrada en este request
                if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                    // 6. Cargar los datos del usuario desde MySQL
                    UserDetails userDetails = userDetailsService.loadUserByUsername(username);

                    // 7. Validar que el token sea correcto y no haya expirado
                    if (jwtUtil.validateToken(token, userDetails)) {

                        // 8. Crear el objeto de autenticación con el usuario y sus roles
                        UsernamePasswordAuthenticationToken authToken =
                                new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities() // roles: ROLE_USER o ROLE_ADMIN
                                );
                        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                        // 9. Registrar la autenticación — Spring Security sabe quién es el usuario
                        SecurityContextHolder.getContext().setAuthentication(authToken);
                    }
                }
            } catch (Exception ignored) {
                // Token inválido o expirado — continúa sin autenticar
                // Spring Security rechazará la petición si el endpoint requiere autenticación
            }
        }

        // 10. Pasar la petición al siguiente filtro o al Controller
        filterChain.doFilter(request, response);
    }
}
