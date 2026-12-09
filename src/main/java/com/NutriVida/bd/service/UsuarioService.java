package com.NutriVida.bd.service;

import com.NutriVida.bd.dto.RegistroRequest;
import com.NutriVida.bd.model.Cliente;
import com.NutriVida.bd.model.Usuario;
import com.NutriVida.bd.repository.ClienteRepository;
import com.NutriVida.bd.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public Usuario registrar(RegistroRequest request) {
        String username = request.getUsername();
        String email = request.getEmail();
        String password = request.getPassword();

        if (usuarioRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("El nombre de usuario ya está en uso");
        }
        if (usuarioRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("El correo ya está registrado");
        }

        Usuario usuario = new Usuario();
        usuario.setUsername(username);
        usuario.setEmail(email);
        usuario.setPasswordHash(passwordEncoder.encode(password));
        usuario.setRol("USER");
        Usuario guardado = usuarioRepository.save(usuario);

        // Crea automáticamente la ficha de cliente vinculada a la cuenta registrada
        if (clienteRepository.findByUsername(username).isEmpty()) {
            Cliente cliente = new Cliente();
            cliente.setUsername(username);
            cliente.setEmail(email);
            cliente.setNombre(hasText(request.getNombre()) ? request.getNombre().trim() : username);
            cliente.setApellido(hasText(request.getApellido()) ? request.getApellido().trim() : "");
            cliente.setRut(hasText(request.getRut()) ? request.getRut().trim() : null);
            cliente.setFechaNacimiento(hasText(request.getFechaNacimiento()) ? request.getFechaNacimiento().trim() : null);
            cliente.setObjetivo(hasText(request.getObjetivo()) ? request.getObjetivo().trim() : null);
            clienteRepository.save(cliente);
        }

        return guardado;
    }

    public Usuario registrar(String username, String email, String password) {
        RegistroRequest req = new RegistroRequest();
        req.setUsername(username);
        req.setEmail(email);
        req.setPassword(password);
        return registrar(req);
    }

    private boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public Optional<Usuario> findByUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }
}
