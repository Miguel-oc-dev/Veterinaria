package com.ejercicio1.veterinaria.dto.mapper;

import com.ejercicio1.veterinaria.dto.MascotaConDuenioDto;
import com.ejercicio1.veterinaria.dto.MascotaRequestDto;
import com.ejercicio1.veterinaria.dto.MascotaResponseDto;
import com.ejercicio1.veterinaria.entity.Mascota;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface MascotaMapper {
    MascotaResponseDto toResponseDto(Mascota mascota);
    List<MascotaConDuenioDto> toResponseDtoDuenio(List<MascotaConDuenioDto> mascotas);

    Mascota toEntity(MascotaRequestDto mascotaRequestDto);

    @Mapping(target = "duenio", ignore = true)
    void updateEntityFromDto(MascotaRequestDto mascotaRequestDto, @MappingTarget Mascota mascota);

    List<MascotaResponseDto> toResponseDto(List<Mascota> mascotas);

}
