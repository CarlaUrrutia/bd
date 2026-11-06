package com.NutriVida.bd.service;

import com.NutriVida.bd.model.Cliente;
import com.NutriVida.bd.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    // Obtener todos los registros
    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    // Buscar por ID
    public Optional<Cliente> findById(Long id) {
        return clienteRepository.findById(id);
    }

    // Guardar / Crear nuevo registro
    public Cliente save(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    // Actualizar registro existente
    public Cliente update(Long id, Cliente cliente) {
        cliente.setId_cliente(id);
        return clienteRepository.save(cliente);
    }

    // Eliminar por ID
    public void deleteById(Long id) {
        clienteRepository.deleteById(id);
    }

}
