package com.NutriVida.bd.service;

import com.NutriVida.bd.model.Servicio;
import com.NutriVida.bd.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

/**
 * ServicioService — lógica de negocio para los planes nutricionales.
 *
 * Es la capa intermedia entre el Controller y el Repository.
 * El Controller recibe la petición HTTP y llama a este Service.
 * Este Service aplica la lógica y llama al Repository para acceder a MySQL.
 *
 * Flujo: ServicioController → ServicioService → ServicioRepository → MySQL
 */
@Service
public class ServicioService {

    // Repository que ejecuta las consultas SQL en MySQL
    @Autowired
    private ServicioRepository servicioRepository;

    /**
     * Devuelve todos los planes de la tabla "servicio".
     * Genera: SELECT * FROM servicio
     */
    public List<Servicio> findAll() {
        return servicioRepository.findAll();
    }

    /**
     * Busca un plan por su ID.
     * Genera: SELECT * FROM servicio WHERE id_servicio = ?
     */
    public Optional<Servicio> findById(Long id) {
        return servicioRepository.findById(id);
    }

    /**
     * Guarda un nuevo plan en MySQL.
     * Genera: INSERT INTO servicio (nombre, descripcion, precio) VALUES (?, ?, ?)
     */
    public Servicio save(Servicio servicio) {
        return servicioRepository.save(servicio);
    }

    /**
     * Actualiza un plan existente en MySQL.
     * Verifica que el plan exista antes de actualizar.
     * Genera: UPDATE servicio SET nombre=?, descripcion=?, precio=? WHERE id_servicio=?
     */
    public Servicio update(Long id, Servicio servicio) {
        if (!servicioRepository.existsById(id)) {
            throw new NoSuchElementException("Servicio no encontrado con id: " + id);
        }
        servicio.setId_servicio(id); // asegura que se actualice el correcto
        return servicioRepository.save(servicio);
    }

    /**
     * Elimina un plan de MySQL por su ID.
     * Verifica que el plan exista antes de eliminar.
     * Genera: DELETE FROM servicio WHERE id_servicio = ?
     */
    public void deleteById(Long id) {
        if (!servicioRepository.existsById(id)) {
            throw new NoSuchElementException("Servicio no encontrado con id: " + id);
        }
        servicioRepository.deleteById(id);
    }
}
