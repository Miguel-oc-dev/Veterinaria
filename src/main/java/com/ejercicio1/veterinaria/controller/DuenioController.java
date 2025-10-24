package com.ejercicio1.veterinaria.controller;

import com.ejercicio1.veterinaria.dto.DuenioRequestDto;
import com.ejercicio1.veterinaria.dto.DuenioResponseDto;
import com.ejercicio1.veterinaria.service.DuenioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/duenio")
@RequiredArgsConstructor
public class DuenioController {
    private final DuenioService duenioService;

    @PostMapping("/crear")
    public ResponseEntity<DuenioRequestDto> crearDuenio(@RequestBody DuenioRequestDto requestDto) {
        DuenioResponseDto duenio = duenioService.crearDuenio(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(requestDto);
    }

    @GetMapping
    public ResponseEntity<List> obtenerDuenios() {
        List<DuenioResponseDto> duenios = new ArrayList<>();
        return ResponseEntity.ok(duenios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DuenioResponseDto> obtenerDuenioPorId(@RequestBody Long idDuenio) {
        DuenioResponseDto duenio = duenioService.obtenerDuenioPorId(idDuenio);
        return ResponseEntity.ok(duenio);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DuenioResponseDto> actualizarDuenio(@RequestBody Long idDuenio, DuenioRequestDto requestDto) {
        DuenioResponseDto duenio = duenioService.actualizarDuenio(idDuenio, requestDto);
        return ResponseEntity.ok(duenio);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarDuenio(@PathVariable Long idDuenio) {
        duenioService.eliminarDuenio(idDuenio);
        return ResponseEntity.noContent().build();
    }
}
