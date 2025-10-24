package com.ejercicio1.veterinaria.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MascotaResponseDto {
    private Long idMascota;
    private String nombre;
    private String especie;
    private String raza;
    private String color;
}
