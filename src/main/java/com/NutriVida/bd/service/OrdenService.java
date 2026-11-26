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

@Service
public class OrdenService {

    @Autowired
    private OrdenRepository ordenRepository;

    public Orden crearOrden(String username, OrdenRequest request) {
        Orden orden = new Orden();
        orden.setUsername(username);
        orden.setFecha(LocalDateTime.now());

        List<OrdenDetalle> detalles = request.getItems().stream().map(item -> {
            OrdenDetalle detalle = new OrdenDetalle();
            detalle.setOrden(orden);
            detalle.setIdServicio(item.getIdServicio());
            detalle.setCantidad(item.getCantidad());
            detalle.setPrecioUnitario(item.getPrecioUnitario());
            return detalle;
        }).collect(Collectors.toList());

        double total = detalles.stream()
                .mapToDouble(d -> d.getPrecioUnitario() * d.getCantidad())
                .sum();

        orden.setTotal(total);
        orden.setDetalles(detalles);

        return ordenRepository.save(orden);
    }

    public List<Orden> findByUsername(String username) {
        return ordenRepository.findByUsername(username);
    }
}
