package com.NutriVida.bd.controller;

import com.NutriVida.bd.model.Servicio;
import com.NutriVida.bd.service.ServicioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * ServicioController — CRUD completo de planes nutricionales.
 *
 * Se conecta con el frontend en dos partes:
 * 1. ProductosContext.jsx (React) → llama a GET /servicios para mostrar el catálogo
 * 2. PanelServicios.jsx (React)   → llama a POST/PUT/DELETE para el CRUD del admin
 *
 * Permisos (definidos en SecurityConfig):
 * - GET /servicios    → público, sin token (cualquiera puede ver el catálogo)
 * - POST/PUT/DELETE   → solo ADMIN (requiere token con rol ADMIN)
 */
@RestController
@RequestMapping("/servicios") // todas las rutas empiezan con /servicios
@Tag(name = "Servicios", description = "CRUD de servicios de nutrición")
public class ServicioController {

    // ServicioService contiene la lógica de negocio y llama al repository
    @Autowired
    private ServicioService servicioService;

    /**
     * GET /servicios — devuelve todos los planes de la tabla "servicio" en MySQL.
     * El frontend (ProductosContext.jsx) llama a este endpoint al cargar la página.
     * No requiere token — es público.
     */
    @GetMapping
    @Operation(summary = "Listar todos los servicios")
    public List<Servicio> findAll() {
        return servicioService.findAll();
    }

    /**
     * GET /servicios/{id} — devuelve un plan específico por su ID.
     * Lo usa el frontend en la vista de detalle de un plan (/producto/:id).
     * No requiere token — es público.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtener servicio por ID")
    public Optional<Servicio> findById(@PathVariable Long id) {
        return servicioService.findById(id);
    }

    /**
     * POST /servicios — crea un nuevo plan en MySQL.
     * Lo usa PanelServicios.jsx cuando el admin llena el formulario y hace click en "Agregar".
     * Requiere token JWT con rol ADMIN.
     */
    @PostMapping
    @Operation(summary = "Crear nuevo servicio")
    public Servicio save(@RequestBody Servicio servicio) {
        return servicioService.save(servicio);
    }

    /**
     * PUT /servicios/{id} — actualiza un plan existente en MySQL.
     * Lo usa PanelServicios.jsx cuando el admin edita un plan y guarda los cambios.
     * Requiere token JWT con rol ADMIN.
     */
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar servicio existente")
    public Servicio update(@PathVariable Long id, @RequestBody Servicio servicio) {
        return servicioService.update(id, servicio);
    }

    /**
     * DELETE /servicios/{id} — elimina un plan de MySQL.
     * Lo usa PanelServicios.jsx cuando el admin hace click en "Eliminar".
     * Requiere token JWT con rol ADMIN.
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar servicio por ID")
    public void deleteById(@PathVariable Long id) {
        servicioService.deleteById(id);
    }
}
