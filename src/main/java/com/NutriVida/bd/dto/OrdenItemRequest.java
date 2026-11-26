package com.NutriVida.bd.dto;

import lombok.Data;

@Data
public class OrdenItemRequest {
    private Long idServicio;
    private Integer cantidad;
    private Double precioUnitario;
}
