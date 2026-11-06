package com.NutriVida.bd.controller;

import com.NutriVida.bd.model.Profesional;
import com.NutriVida.bd.service.ProfesionalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/profesionales")
public class ProfesionalController {

    @Autowired
    private ProfesionalService profesionalService;

    // GET todos los profesionales
    @GetMapping
    public List<Profesional> findAll() {
        return profesionalService.findAll();
    }

    // GET profesional por ID
    @GetMapping("/{id}")
    public Optional<Profesional> findById(@PathVariable Long id) {
        return profesionalService.findById(id);
    }

    // POST crear nuevo profesional
    @PostMapping
    public Profesional save(@RequestBody Profesional profesional) {
        return profesionalService.save(profesional);
    }

    // PUT actualizar profesional existente
    @PutMapping("/{id}")
    public Profesional update(@PathVariable Long id, @RequestBody Profesional profesional) {
        return profesionalService.update(id, profesional);
    }

    // DELETE eliminar profesional por ID
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        profesionalService.deleteById(id);
    }

}
