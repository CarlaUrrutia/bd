package com.NutriVida.bd.controller;

import com.NutriVida.bd.model.Cliente;
import com.NutriVida.bd.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * ClienteController — CRUD completo de clientes de la clínica.
 *
 * Se conecta con el frontend en PanelClientes.jsx y MiPerfil.jsx (React).
 * Los pacientes se registran por su cuenta y pueden ver/editar solo su ficha;
 * el admin puede consultar, editar y eliminar clientes desde el Panel.
 *
 * Permisos (definidos en SecurityConfig):
 * - GET/PUT /clientes/mi-perfil → USER o ADMIN (requiere token, solo ficha propia)
 * - GET/POST/PUT/DELETE /clientes/** → solo ADMIN (requiere token con rol ADMIN)
 */
@RestController
@RequestMapping("/clientes")
@Tag(name = "Clientes", description = "CRUD de clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    /**
     * GET /clientes — devuelve todos los clientes de MySQL.
     * Lo usa PanelClientes.jsx al cargar la pestaña de clientes en el Panel.
     * Requiere token (USER o ADMIN).
     */
    @GetMapping
    @Operation(summary = "Listar todos los clientes")
    public List<Cliente> findAll() {
        return clienteService.findAll();
    }

    /**
     * GET /clientes/{id} — devuelve un cliente específico por su ID.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtener cliente por ID")
    public Optional<Cliente> findById(@PathVariable Long id) {
        return clienteService.findById(id);
    }

    /**
     * POST /clientes — crea un nuevo cliente en MySQL.
     * Lo usa PanelClientes.jsx cuando el admin llena el formulario y hace click en "Agregar cliente".
     * Requiere token JWT con rol ADMIN.
     */
    @PostMapping
    @Operation(summary = "Crear nuevo cliente")
    public Cliente save(@RequestBody Cliente cliente) {
        return clienteService.save(cliente);
    }

    /**
     * PUT /clientes/{id} — actualiza un cliente existente en MySQL.
     * Lo usa PanelClientes.jsx cuando el admin edita un cliente y guarda los cambios.
     * Requiere token JWT con rol ADMIN.
     */
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar cliente existente")
    public Cliente update(@PathVariable Long id, @RequestBody Cliente cliente) {
        return clienteService.update(id, cliente);
    }

    /**
     * GET /clientes/mi-perfil — devuelve la ficha de cliente del usuario autenticado.
     */
    @GetMapping("/mi-perfil")
    @Operation(summary = "Obtener perfil del cliente autenticado")
    public Cliente getMiPerfil(Authentication authentication) {
        return clienteService.findMiPerfil(authentication.getName());
    }

    /**
     * PUT /clientes/mi-perfil — actualiza solo los datos propios del cliente autenticado.
     */
    @PutMapping("/mi-perfil")
    @Operation(summary = "Actualizar perfil del cliente autenticado")
    public Cliente updateMiPerfil(@RequestBody Cliente datos, Authentication authentication) {
        return clienteService.updateMiPerfil(authentication.getName(), datos);
    }

    /**
     * DELETE /clientes/{id} — elimina un cliente de MySQL.
     * Lo usa PanelClientes.jsx cuando el admin hace click en "Eliminar".
     * Requiere token JWT con rol ADMIN.
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar cliente por ID")
    public void deleteById(@PathVariable Long id) {
        clienteService.deleteById(id);
    }
}
