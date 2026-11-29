package com.NutriVida.bd.controller;

import com.NutriVida.bd.model.Profesional;
import com.NutriVida.bd.service.ProfesionalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * ProfesionalController — CRUD completo de nutricionistas de la clínica.
 *
 * Se conecta con el frontend en PanelProfesionales.jsx (React).
 * El admin puede crear, ver, editar y eliminar profesionales desde el Panel.
 *
 * Los profesionales también aparecen en PanelClientes.jsx como select
 * para asignar un nutricionista a cada cliente.
 *
 * Permisos (definidos en SecurityConfig):
 * - GET /profesionales   → USER o ADMIN (requiere token)
 * - POST/PUT/DELETE      → solo ADMIN (requiere token con rol ADMIN)
 */
@RestController
@RequestMapping("/profesionales")
@Tag(name = "Profesionales", description = "CRUD de profesionales de nutrición")
public class ProfesionalController {

    @Autowired
    private ProfesionalService profesionalService;

    /**
     * GET /profesionales — devuelve todos los profesionales de MySQL.
     * Lo usan PanelProfesionales.jsx y PanelClientes.jsx al cargar el Panel.
     * Requiere token (USER o ADMIN).
     */
    @GetMapping
    @Operation(summary = "Listar todos los profesionales")
    public List<Profesional> findAll() {
        return profesionalService.findAll();
    }

    /**
     * GET /profesionales/{id} — devuelve un profesional por su ID.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtener profesional por ID")
    public Optional<Profesional> findById(@PathVariable Long id) {
        return profesionalService.findById(id);
    }

    /**
     * POST /profesionales — crea un nuevo profesional en MySQL.
     * Lo usa PanelProfesionales.jsx cuando el admin llena el formulario y hace click en "Agregar profesional".
     * Requiere token JWT con rol ADMIN.
     */
    @PostMapping
    @Operation(summary = "Crear nuevo profesional")
    public Profesional save(@RequestBody Profesional profesional) {
        return profesionalService.save(profesional);
    }

    /**
     * PUT /profesionales/{id} — actualiza un profesional en MySQL.
     * Lo usa PanelProfesionales.jsx cuando el admin edita y guarda cambios.
     * Requiere token JWT con rol ADMIN.
     */
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar profesional existente")
    public Profesional update(@PathVariable Long id, @RequestBody Profesional profesional) {
        return profesionalService.update(id, profesional);
    }

    /**
     * DELETE /profesionales/{id} — elimina un profesional de MySQL.
     * Lo usa PanelProfesionales.jsx cuando el admin hace click en "Eliminar".
     * IMPORTANTE: si el profesional tiene clientes asignados, la BD lanzará error
     * por la FK constraint — el frontend muestra el mensaje correspondiente.
     * Requiere token JWT con rol ADMIN.
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar profesional por ID")
    public void deleteById(@PathVariable Long id) {
        profesionalService.deleteById(id);
    }
}
