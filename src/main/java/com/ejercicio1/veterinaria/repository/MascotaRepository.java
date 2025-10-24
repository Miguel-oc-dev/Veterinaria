package com.ejercicio1.veterinaria.repository;

import com.ejercicio1.veterinaria.dto.MascotaConDuenioDto;
import com.ejercicio1.veterinaria.entity.Duenio;
import com.ejercicio1.veterinaria.entity.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MascotaRepository extends JpaRepository<Mascota, Long> {
    List<MascotaConDuenioDto> findByEspecieAndRaza(@Param("especie") String especie, String raza);
    List<MascotaConDuenioDto> findByDuenio(@Param("duenioId") String duenio);
    Mascota findByIdWithDuenio(@Param("id") Long idDuenio);

    String duenio(Duenio duenio);
}
