package com.NutriVida.bd.controller;

import com.NutriVida.bd.dto.OrdenRequest;
import com.NutriVida.bd.model.Orden;
import com.NutriVida.bd.service.OrdenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ordenes")
@Tag(name = "Órdenes", description = "Órdenes de compra de planes de nutrición")
public class OrdenController {

    @Autowired
    private OrdenService ordenService;

    @PostMapping
    @Operation(summary = "Crear una nueva orden a partir del carrito")
    public ResponseEntity<Orden> crearOrden(@RequestBody OrdenRequest request, Authentication authentication) {
        Orden orden = ordenService.crearOrden(authentication.getName(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(orden);
    }

    @GetMapping("/mias")
    @Operation(summary = "Listar las órdenes del usuario autenticado")
    public List<Orden> misOrdenes(Authentication authentication) {
        return ordenService.findByUsername(authentication.getName());
    }
}
