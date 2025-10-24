package com.ejercicio1.veterinaria.repository;

import com.ejercicio1.veterinaria.entity.Duenio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DuenioRepository extends JpaRepository<Duenio, Long> {

    Optional<Duenio> findByDni(String dni);
    boolean existsDuenioByDni(String dni);
    Optional<Duenio> findByMascota(Long idMascota);

}
