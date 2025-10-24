package com.ejercicio1.veterinaria.service;

import com.ejercicio1.veterinaria.dto.MascotaConDuenioDto;
import com.ejercicio1.veterinaria.dto.MascotaRequestDto;
import com.ejercicio1.veterinaria.dto.MascotaResponseDto;
import com.ejercicio1.veterinaria.dto.mapper.MascotaMapper;
import com.ejercicio1.veterinaria.entity.Mascota;
import com.ejercicio1.veterinaria.repository.DuenioRepository;
import com.ejercicio1.veterinaria.repository.MascotaRepository;
import com.ejercicio1.veterinaria.service.interfaces.IMascotaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class MascotaService implements IMascotaService {

    private final MascotaRepository mascotaRepository;
    private final DuenioRepository duenioRepository;
    private final MascotaMapper mascotaMapper;

    @Override
    @Transactional
    public MascotaResponseDto crearMascota(MascotaRequestDto requestDto) {
        Mascota mascota = mascotaMapper.toEntity(requestDto);
        mascotaRepository.save(mascota);
        log.info("Mascota guardada: {}", mascota.getIdMascota());
        return mascotaMapper.toResponseDto(mascota);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MascotaResponseDto> obtenerTodasMascotas() {
        log.info("Obteniendo todas las mascotas");
        List<Mascota> mascotas = mascotaRepository.findAll();
        return mascotaMapper.toResponseDto(mascotas);
    }

    @Override
    @Transactional(readOnly = true)
    public MascotaResponseDto obtenerMascotaPorId(Long idMascota) {
        log.info("Obteniendo mascota por id: {}", idMascota);
        Mascota mascota = mascotaRepository.findById(idMascota)
                .orElseThrow(() -> new RuntimeException("No existe la mascota con el ID"));
        return mascotaMapper.toResponseDto(mascota);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MascotaConDuenioDto> buscarMascotasPorEspecieYRaza(String especie, String raza) {
        log.info("Obteniendo mascotas por especie: {} y raza: {}", especie, raza);
        List<MascotaConDuenioDto> mascotas = mascotaRepository.findByEspecieAndRaza(especie, raza);
        return mascotaMapper.toResponseDtoDuenio(mascotas);
    }

//    // Pendiente
//    @Override
//    @Transactional(readOnly = true)
//    public List<MascotaConDuenioDto> obtenerMascotasConDuenio(Long idDuenio) {
//        log.info("Obteniendo todas las mascotas con dueño");
//        List<MascotaConDuenioDto> mascotas = duenioRepository.findByDni(idDuenio);
//        return mascotaMapper.toResponseDtoDuenio(mascotas);
//    }

    @Override
    @Transactional
    public MascotaResponseDto actualizarMascota(Long idMascota, MascotaRequestDto requestDto) {
        log.info("Actualizando mascota con el ID: {}", idMascota);
        Mascota mascota = mascotaRepository.findById(idMascota)
                .orElseThrow(() -> new RuntimeException("No existe la mascota con el ID"));

        mascotaMapper.updateEntityFromDto(requestDto, mascota);
        Mascota mascotaActualizada = mascotaRepository.save(mascota);
        return mascotaMapper.toResponseDto(mascotaActualizada);
    }

    @Override
    @Transactional
    public void eliminarMascota(Long id) {
        log.info("Eliminando mascota con el ID: {}", id);

        if(!mascotaRepository.existsById(id)){
            throw new RuntimeException("No existe la mascota con el ID");
        }
        mascotaRepository.deleteById(id);
    }
}





