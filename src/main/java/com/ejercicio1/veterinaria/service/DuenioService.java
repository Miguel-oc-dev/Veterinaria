package com.ejercicio1.veterinaria.service;

import com.ejercicio1.veterinaria.dto.DuenioRequestDto;
import com.ejercicio1.veterinaria.dto.DuenioResponseDto;
import com.ejercicio1.veterinaria.dto.mapper.DuenioMapper;
import com.ejercicio1.veterinaria.entity.Duenio;
import com.ejercicio1.veterinaria.repository.DuenioRepository;
import com.ejercicio1.veterinaria.service.interfaces.IDuenioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class DuenioService implements IDuenioService {

    private final DuenioRepository duenioRepository;
    private final DuenioMapper duenioMapper;

    public DuenioResponseDto crearDuenio(DuenioRequestDto requestDto) {

        if (duenioRepository.existsDuenioByDni(requestDto.getDni())) {
            throw new RuntimeException("Ya existe un dueño con el DNI: ");
        }

        Duenio guardar = duenioMapper.toEntity(requestDto);
        duenioRepository.save(guardar);
        log.info("Duenio guardado: {}", guardar.getIdDuenio());
        return duenioMapper.toResponseDto(guardar);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DuenioResponseDto> obtenerDuenios() {
        log.info("Obteniendo todos los dueños");
        List<Duenio> duenios = duenioRepository.findAll();
        return duenioMapper.toResponseDtoList(duenios);
    }

    @Override
    @Transactional(readOnly = true)
    public DuenioResponseDto obtenerDuenioPorId(Long idDuenio) {
        log.info("Obteniendo dueño con ID: {}", idDuenio);
        Duenio duenio = duenioRepository.findByMascota(idDuenio)
                .orElseThrow(() -> new RuntimeException("Dueño no encontrado con ID: " ));
        return duenioMapper.toResponseDto(duenio);
    }

    @Override
    public DuenioResponseDto actualizarDuenio(Long idDuenio, DuenioRequestDto requestDto) {
        log.info("Actualizando dueño con ID: {}", idDuenio);
        Duenio duenio = duenioRepository.findById(idDuenio)
                .orElseThrow(() -> new RuntimeException("Dueño no encontrado con ID: "));

        duenioMapper.updateEntityFromDto(requestDto, duenio);
        Duenio duenioActualizado = duenioRepository.save(duenio);
        return duenioMapper.toResponseDto(duenioActualizado);
    }

    @Override
    @Transactional
    public void eliminarDuenio(Long idDuenio) {
        log.info("Eliminando dueño con ID: {}", idDuenio);
        if (!duenioRepository.existsById(idDuenio)) {
            throw new RuntimeException("Dueño no encontrado con ID: ");
        }
        duenioRepository.deleteById(idDuenio);
    }
}
