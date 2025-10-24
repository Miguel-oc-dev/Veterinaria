package com.ejercicio1.veterinaria.dto;

import lombok.Data;

import java.util.List;

@Data
public class DuenioResponseDto {

    private Long idDuenio;
    private String dni;
    private String nombre;
    private String apellido;
    private String celular;
    private List<MascotaResponseDto> mascotas;

}
