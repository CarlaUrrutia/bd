package com.NutriVida.bd.controller;

import com.NutriVida.bd.model.Profesional;
import com.NutriVida.bd.service.ProfesionalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/profesionales")
@Tag(name = "Profesionales", description = "CRUD de profesionales de nutrición")
public class ProfesionalController {

    @Autowired
    private ProfesionalService profesionalService;

    @GetMapping
    @Operation(summary = "Listar todos los profesionales")
    public List<Profesional> findAll() {
        return profesionalService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener profesional por ID")
    public Optional<Profesional> findById(@PathVariable Long id) {
        return profesionalService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Crear nuevo profesional")
    public Profesional save(@RequestBody Profesional profesional) {
        return profesionalService.save(profesional);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar profesional existente")
    public Profesional update(@PathVariable Long id, @RequestBody Profesional profesional) {
        return profesionalService.update(id, profesional);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar profesional por ID")
    public void deleteById(@PathVariable Long id) {
        profesionalService.deleteById(id);
    }
}
