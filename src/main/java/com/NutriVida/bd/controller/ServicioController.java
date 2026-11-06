package com.NutriVida.bd.controller;

import com.NutriVida.bd.model.Servicio;
import com.NutriVida.bd.service.ServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/servicios")
public class ServicioController {

    @Autowired
    private ServicioService servicioService;

    // GET todos los servicios
    @GetMapping
    public List<Servicio> findAll() {
        return servicioService.findAll();
    }

    // GET servicio por ID
    @GetMapping("/{id}")
    public Optional<Servicio> findById(@PathVariable Long id) {
        return servicioService.findById(id);
    }

    // POST crear nuevo servicio
    @PostMapping
    public Servicio save(@RequestBody Servicio servicio) {
        return servicioService.save(servicio);
    }

    // PUT actualizar servicio existente
    @PutMapping("/{id}")
    public Servicio update(@PathVariable Long id, @RequestBody Servicio servicio) {
        return servicioService.update(id, servicio);
    }

    // DELETE eliminar servicio por ID
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        servicioService.deleteById(id);
    }

}
