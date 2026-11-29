package com.NutriVida.bd.service;

import com.NutriVida.bd.dto.OrdenRequest;
import com.NutriVida.bd.model.Orden;
import com.NutriVida.bd.model.OrdenDetalle;
import com.NutriVida.bd.repository.OrdenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * OrdenService — lógica de negocio para las compras del carrito.
 *
 * Cuando el usuario hace click en "Finalizar Compra" en Carrito.jsx:
 * 1. Carrito.jsx llama a POST /ordenes con la lista de planes
 * 2. OrdenController recibe la petición y llama a crearOrden()
 * 3. Este service crea la orden y sus detalles y los guarda en MySQL
 *
 * Flujo: OrdenController → OrdenService → OrdenRepository → MySQL
 */
@Service
public class OrdenService {

    // Repository que ejecuta las consultas SQL en MySQL
    @Autowired
    private OrdenRepository ordenRepository;

    /**
     * Crea una nueva orden con todos sus detalles y la guarda en MySQL.
     *
     * Guarda en dos tablas:
     * - "orden": cabecera con username, fecha y total
     * - "orden_detalle": un registro por cada plan del carrito
     *
     * @param username el username del usuario (extraído del token JWT)
     * @param request  contiene la lista de planes del carrito
     */
    public Orden crearOrden(String username, OrdenRequest request) {
        // Crear la cabecera de la orden
        Orden orden = new Orden();
        orden.setUsername(username);  // quién compró
        orden.setFecha(LocalDateTime.now()); // cuándo compró

        // Convertir cada item del carrito en un OrdenDetalle
        List<OrdenDetalle> detalles = request.getItems().stream().map(item -> {
            OrdenDetalle detalle = new OrdenDetalle();
            detalle.setOrden(orden);                        // referencia a la orden padre
            detalle.setIdServicio(item.getIdServicio());    // qué plan compró
            detalle.setCantidad(item.getCantidad());         // cuántas unidades
            detalle.setPrecioUnitario(item.getPrecioUnitario()); // precio al momento de comprar
            return detalle;
        }).collect(Collectors.toList());

        // Calcular el total sumando precio * cantidad de cada detalle
        double total = detalles.stream()
                .mapToDouble(d -> d.getPrecioUnitario() * d.getCantidad())
                .sum();

        orden.setTotal(total);
        orden.setDetalles(detalles);

        // Guardar en MySQL — gracias a CascadeType.ALL en Orden,
        // los detalles se guardan automáticamente junto con la orden
        return ordenRepository.save(orden);
    }

    /**
     * Devuelve todas las órdenes de un usuario específico.
     * Lo usa MiPerfil.jsx para mostrar el historial de compras.
     * Genera: SELECT * FROM orden WHERE username = ?
     */
    public List<Orden> findByUsername(String username) {
        return ordenRepository.findByUsername(username);
    }
}
