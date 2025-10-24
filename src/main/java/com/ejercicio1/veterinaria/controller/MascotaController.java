package com.ejercicio1.veterinaria.controller;

import com.ejercicio1.veterinaria.dto.MascotaRequestDto;
import com.ejercicio1.veterinaria.dto.MascotaResponseDto;
import com.ejercicio1.veterinaria.service.MascotaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/mascotas")
@RequiredArgsConstructor
public class MascotaController {

    private final MascotaService mascotaService;

    @PostMapping("/crear")
    public ResponseEntity<MascotaRequestDto> crearMascota(@RequestBody MascotaRequestDto requestDto) {
        MascotaResponseDto duenio = mascotaService.crearMascota(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(requestDto);
    }

    @GetMapping
    public ResponseEntity<List<MascotaResponseDto>> obtenerMascotas() {
        List<MascotaResponseDto> mascotas = new ArrayList<>();
        return ResponseEntity.ok(mascotas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MascotaResponseDto> obtenerMascotaPorId(@RequestBody Long idMascota) {
        MascotaResponseDto duenio = mascotaService.obtenerMascotaPorId(idMascota);
        return ResponseEntity.ok(duenio);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MascotaResponseDto> actualizarDuenio(@RequestBody Long idMascota, MascotaRequestDto requestDto) {
        MascotaResponseDto duenio = mascotaService.actualizarMascota(idMascota, requestDto);
        return ResponseEntity.ok(duenio);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarMascota(@PathVariable Long idMascota) {
        mascotaService.eliminarMascota(idMascota);
        return ResponseEntity.noContent().build();
    }

}
