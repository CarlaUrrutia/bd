package com.NutriVida.bd.service;

import com.NutriVida.bd.model.Cliente;
import com.NutriVida.bd.model.Usuario;
import com.NutriVida.bd.repository.ClienteRepository;
import com.NutriVida.bd.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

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

    // Actualizar registro existente (Admin) conservando campos del perfil si no se envían
    public Cliente update(Long id, Cliente cliente) {
        Cliente existente = clienteRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Cliente no encontrado con id: " + id));
        existente.setNombre(cliente.getNombre());
        existente.setApellido(cliente.getApellido());
        existente.setEmail(cliente.getEmail());
        existente.setId_profesional(cliente.getId_profesional());
        if (cliente.getRut() != null) existente.setRut(cliente.getRut());
        if (cliente.getFechaNacimiento() != null) existente.setFechaNacimiento(cliente.getFechaNacimiento());
        if (cliente.getObjetivo() != null) existente.setObjetivo(cliente.getObjetivo());
        return clienteRepository.save(existente);
    }

    // Obtener perfil del cliente autenticado (por username del token JWT)
    public Cliente findMiPerfil(String username) {
        Optional<Cliente> porUsername = clienteRepository.findByUsername(username);
        if (porUsername.isPresent()) {
            return porUsername.get();
        }
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new NoSuchElementException("Perfil de cliente no encontrado para: " + username));
        Cliente nuevo = new Cliente();
        nuevo.setUsername(usuario.getUsername());
        nuevo.setEmail(usuario.getEmail());
        nuevo.setNombre(usuario.getUsername());
        nuevo.setApellido("");
        return clienteRepository.save(nuevo);
    }

    // Actualizar solo los datos propios del cliente autenticado
    public Cliente updateMiPerfil(String username, Cliente datos) {
        Cliente existente = findMiPerfil(username);
        if (datos.getNombre() != null && !datos.getNombre().trim().isEmpty()) {
            existente.setNombre(datos.getNombre().trim());
        }
        if (datos.getApellido() != null) {
            existente.setApellido(datos.getApellido().trim());
        }
        if (datos.getRut() != null) {
            existente.setRut(datos.getRut().trim());
        }
        if (datos.getFechaNacimiento() != null) {
            existente.setFechaNacimiento(datos.getFechaNacimiento().trim());
        }
        if (datos.getObjetivo() != null) {
            existente.setObjetivo(datos.getObjetivo().trim());
        }
        return clienteRepository.save(existente);
    }

    // Eliminar por ID
    public void deleteById(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new NoSuchElementException("Cliente no encontrado con id: " + id);
        }
        clienteRepository.deleteById(id);
    }

}
