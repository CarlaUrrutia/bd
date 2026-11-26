package com.NutriVida.bd.service;

import com.NutriVida.bd.model.Profesional;
import com.NutriVida.bd.repository.ProfesionalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class ProfesionalService {

    @Autowired
    private ProfesionalRepository profesionalRepository;

    // Obtener todos los registros
    public List<Profesional> findAll() {
        return profesionalRepository.findAll();
    }

    // Buscar por ID
    public Optional<Profesional> findById(Long id) {
        return profesionalRepository.findById(id);
    }

    // Guardar / Crear nuevo registro
    public Profesional save(Profesional profesional) {
        return profesionalRepository.save(profesional);
    }

    // Actualizar registro existente
    public Profesional update(Long id, Profesional profesional) {
        if (!profesionalRepository.existsById(id)) {
            throw new NoSuchElementException("Profesional no encontrado con id: " + id);
        }
        profesional.setId_profesional(id);
        return profesionalRepository.save(profesional);
    }

    // Eliminar por ID
    public void deleteById(Long id) {
        if (!profesionalRepository.existsById(id)) {
            throw new NoSuchElementException("Profesional no encontrado con id: " + id);
        }
        profesionalRepository.deleteById(id);
    }

}
