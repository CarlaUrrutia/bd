package com.NutriVida.bd.controller;

import com.NutriVida.bd.model.Servicio;
import com.NutriVida.bd.service.ServicioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/servicios")
@Tag(name = "Servicios", description = "CRUD de servicios de nutrición")
public class ServicioController {

    @Autowired
    private ServicioService servicioService;

    @GetMapping
    @Operation(summary = "Listar todos los servicios")
    public List<Servicio> findAll() {
        return servicioService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener servicio por ID")
    public Optional<Servicio> findById(@PathVariable Long id) {
        return servicioService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Crear nuevo servicio")
    public Servicio save(@RequestBody Servicio servicio) {
        return servicioService.save(servicio);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar servicio existente")
    public Servicio update(@PathVariable Long id, @RequestBody Servicio servicio) {
        return servicioService.update(id, servicio);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar servicio por ID")
    public void deleteById(@PathVariable Long id) {
        servicioService.deleteById(id);
    }
}
