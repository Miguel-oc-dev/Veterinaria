package com.ejercicio1.veterinaria.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "mascota")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Duenio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_duenio")
    private int idDuenio;

    @NotBlank
    @Column(nullable = false, length = 50, unique = true)
    private String dni;

    @NotBlank
    @Column(nullable = false, length = 100, unique = true)
    private String nombre;

    @NotBlank
    @Column(nullable = false, length = 100, unique = true)
    private String apellido;

    @NotBlank
    @Column(nullable = false, length = 20, unique = true)
    private String celular;

    @OneToMany(mappedBy = "mascota")
    @Builder.Default
    private List<Mascota> mascotas = new ArrayList<>();
}
