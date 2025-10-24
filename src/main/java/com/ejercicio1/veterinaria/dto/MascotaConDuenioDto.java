package com.ejercicio1.veterinaria.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MascotaConDuenioDto {
    private Long idMascota;
    private String nombreMascota;
    private String especie;
    private String raza;

    private String nombreDuenio;
    private String apellidoDuenio;
}
