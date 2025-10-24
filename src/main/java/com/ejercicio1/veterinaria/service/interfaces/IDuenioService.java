package com.ejercicio1.veterinaria.service.interfaces;

import com.ejercicio1.veterinaria.dto.DuenioRequestDto;
import com.ejercicio1.veterinaria.dto.DuenioResponseDto;

import java.util.List;

public interface IDuenioService {

    DuenioResponseDto crearDuenio(DuenioRequestDto duenioRequestDto);
    List<DuenioResponseDto> obtenerDuenios();
    DuenioResponseDto obtenerDuenioPorId(Long idDuenio);
    DuenioResponseDto actualizarDuenio(Long idDuenio, DuenioRequestDto duenioRequestDto);
    void eliminarDuenio(Long idDuenio);
}
