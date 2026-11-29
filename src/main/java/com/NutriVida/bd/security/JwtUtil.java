package com.NutriVida.bd.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.function.Function;

/**
 * JwtUtil — utilidad para generar y validar tokens JWT.
 *
 * JWT (JSON Web Token) es una cadena cifrada que el backend entrega al
 * usuario al hacer login. El frontend la guarda en localStorage y la envía
 * en cada petición protegida en el header: Authorization: Bearer <token>
 *
 * El token contiene:
 * - El username del usuario
 * - La fecha de emisión
 * - La fecha de expiración (24 horas)
 * - Una firma digital para verificar que no fue alterado
 */
@Component
public class JwtUtil {

    // Clave secreta definida en application.properties (jwt.secret)
    // Se usa para firmar y verificar los tokens
    @Value("${jwt.secret}")
    private String secret;

    // Tiempo de expiración en milisegundos (86400000 = 24 horas)
    // Definido en application.properties (jwt.expiration)
    @Value("${jwt.expiration}")
    private long expiration;

    /**
     * Genera la clave de firma a partir del secreto configurado.
     * Usa el algoritmo HMAC-SHA256.
     */
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Genera un token JWT para el usuario dado.
     * Este token se devuelve al frontend en la respuesta del login.
     *
     * @param username nombre del usuario autenticado
     * @return token JWT como String
     */
    public String generateToken(String username) {
        return Jwts.builder()
                .subject(username)                                          // quién es el usuario
                .issuedAt(new Date())                                       // cuándo se creó
                .expiration(new Date(System.currentTimeMillis() + expiration)) // cuándo expira
                .signWith(getSigningKey())                                  // firma el token
                .compact();                                                  // genera el String final
    }

    /**
     * Extrae el username del token JWT.
     * El backend usa esto para saber quién hizo la petición.
     */
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * Valida que el token sea correcto y no haya expirado.
     * Se llama en JwtAuthenticationFilter para cada petición.
     */
    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }

    /**
     * Verifica si el token ya expiró comparando la fecha de expiración con la fecha actual.
     */
    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }

    /**
     * Método genérico para extraer cualquier dato del token.
     * Parsea el token, verifica la firma y devuelve el campo solicitado.
     */
    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        Claims claims = Jwts.parser()
                .verifyWith(getSigningKey()) // verifica que la firma sea válida
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claimsResolver.apply(claims);
    }
}
