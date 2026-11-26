package com.NutriVida.bd.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrdenRequest {
    private List<OrdenItemRequest> items;
}
