package com.NutriVida.bd.controller;

import com.NutriVida.bd.dto.OrdenRequest;
import com.NutriVida.bd.model.Orden;
import com.NutriVida.bd.service.OrdenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * OrdenController — maneja las compras del carrito.
 *
 * Se conecta con el frontend en dos partes:
 * 1. Carrito.jsx → llama a POST /ordenes cuando el usuario finaliza la compra
 * 2. MiPerfil.jsx → llama a GET /ordenes/mias para ver el historial de compras
 *
 * Permisos (definidos en SecurityConfig):
 * - POST /ordenes      → USER o ADMIN (requiere token)
 * - GET /ordenes/mias  → USER o ADMIN (requiere token)
 *
 * El parámetro Authentication se inyecta automáticamente por Spring Security
 * y contiene los datos del usuario autenticado (extraídos del token JWT).
 */
@RestController
@RequestMapping("/ordenes")
@Tag(name = "Órdenes", description = "Órdenes de compra de planes de nutrición")
public class OrdenController {

    @Autowired
    private OrdenService ordenService;

    /**
     * POST /ordenes — crea una nueva orden desde el carrito.
     *
     * El frontend (Carrito.jsx) envía:
     * Body: { "items": [{ "idServicio": 1, "cantidad": 1, "precioUnitario": 25000 }] }
     * Header: Authorization: Bearer <token>
     *
     * El backend extrae el username del token JWT (authentication.getName())
     * y guarda la orden en las tablas "orden" y "orden_detalle" de MySQL.
     *
     * @param request  contiene la lista de planes del carrito
     * @param authentication datos del usuario autenticado (del token JWT)
     */
    @PostMapping
    @Operation(summary = "Crear una nueva orden a partir del carrito")
    public ResponseEntity<Orden> crearOrden(@RequestBody OrdenRequest request, Authentication authentication) {
        // authentication.getName() devuelve el username del token JWT
        Orden orden = ordenService.crearOrden(authentication.getName(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(orden);
    }

    /**
     * GET /ordenes/mias — devuelve las órdenes del usuario autenticado.
     *
     * El frontend (MiPerfil.jsx) llama a este endpoint para mostrar
     * el historial de compras del usuario logueado.
     * Filtra por username — cada usuario solo ve sus propias órdenes.
     *
     * @param authentication datos del usuario autenticado (del token JWT)
     */
    @GetMapping("/mias")
    @Operation(summary = "Listar las órdenes del usuario autenticado")
    public List<Orden> misOrdenes(Authentication authentication) {
        // Busca en MySQL solo las órdenes del usuario del token
        return ordenService.findByUsername(authentication.getName());
    }
}
