package com.ejercicio1.veterinaria.dto.mapper;

import com.ejercicio1.veterinaria.dto.DuenioRequestDto;
import com.ejercicio1.veterinaria.dto.DuenioResponseDto;
import com.ejercicio1.veterinaria.entity.Duenio;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface DuenioMapper {

    DuenioResponseDto toResponseDto(Duenio duenio);
    List<DuenioResponseDto> toResponseDtoList(List<Duenio> duenios);
    Duenio toEntity(DuenioRequestDto duenioRequestDto);
    void updateEntityFromDto(DuenioRequestDto duenioRequestDto, @MappingTarget Duenio duenio);
}
