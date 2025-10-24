package com.ejercicio1.veterinaria.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "mascota")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Mascota {

    @Id
    @GeneratedValue
    @Column(name = "id_mascota")
    private Long idMascota;

    @NotBlank
    @Column(nullable = false, length = 100, unique = true)
    private String nombre;

    @NotBlank
    @Column(nullable = false, length = 50, unique = true)
    private String especie;

    @NotBlank
    @Column(nullable = false, length = 50, unique = true)
    private String raza;

    @NotBlank
    @Column(nullable = false, length = 30, unique = true)
    private String color;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "duenio_id", nullable = false)
    @JsonBackReference
    private Duenio duenio;

}
