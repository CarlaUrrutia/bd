package com.NutriVida.bd.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuración de CORS (Cross-Origin Resource Sharing).
 *
 * Sin esta clase, el navegador bloquearía las peticiones del frontend
 * (localhost:5173) al backend (localhost:8080) porque son puertos distintos.
 * Aquí le decimos al backend que confíe en esos orígenes.
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // aplica a todos los endpoints
                .allowedOrigins(
                    "http://localhost:5173", // frontend con Vite (React)
                    "http://localhost:3000"  // alternativa con Create React App
                )
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // métodos HTTP permitidos
                .allowedHeaders("*"); // acepta cualquier header (incluido Authorization con JWT)
    }
}
