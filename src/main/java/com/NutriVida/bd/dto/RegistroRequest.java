package com.NutriVida.bd.dto;

import lombok.Data;

@Data
public class RegistroRequest {
    private String username;
    private String email;
    private String password;
    private String nombre;
    private String apellido;
    private String rut;
    private String fechaNacimiento;
    private String objetivo;
}
