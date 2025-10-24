package com.ejercicio1.veterinaria.service.interfaces;

import com.ejercicio1.veterinaria.dto.MascotaConDuenioDto;
import com.ejercicio1.veterinaria.dto.MascotaRequestDto;
import com.ejercicio1.veterinaria.dto.MascotaResponseDto;

import java.util.List;

public interface IMascotaService {

    MascotaResponseDto crearMascota(MascotaRequestDto requestDto);
    List<MascotaResponseDto> obtenerTodasMascotas();
    MascotaResponseDto obtenerMascotaPorId(Long idMascota);
    List<MascotaConDuenioDto> buscarMascotasPorEspecieYRaza(String especie, String raza);
    List<MascotaConDuenioDto> obtenerMascotasConDuenio();
    MascotaResponseDto actualizarMascota(Long idMascota, MascotaRequestDto requestDto);
    void eliminarMascota(Long idMascota);
}
