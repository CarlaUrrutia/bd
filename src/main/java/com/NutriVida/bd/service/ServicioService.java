package com.NutriVida.bd.service;

import com.NutriVida.bd.model.Servicio;
import com.NutriVida.bd.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioService {

    @Autowired
    private ServicioRepository servicioRepository;

    // Obtener todos los registros
    public List<Servicio> findAll() {
        return servicioRepository.findAll();
    }

    // Buscar por ID
    public Optional<Servicio> findById(Long id) {
        return servicioRepository.findById(id);
    }

    // Guardar / Crear nuevo registro
    public Servicio save(Servicio servicio) {
        return servicioRepository.save(servicio);
    }

    // Actualizar registro existente
    public Servicio update(Long id, Servicio servicio) {
        servicio.setId_servicio(id);
        return servicioRepository.save(servicio);
    }

    // Eliminar por ID
    public void deleteById(Long id) {
        servicioRepository.deleteById(id);
    }

}
