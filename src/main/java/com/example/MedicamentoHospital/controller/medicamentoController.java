package com.example.MedicamentoHospital.controller;

import com.example.MedicamentoHospital.dto.request.medicamentoRequestDTO;
import com.example.MedicamentoHospital.model.entity.medicamento;
import com.example.MedicamentoHospital.service.medicamentoService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/medicamentos")
@RequiredArgsConstructor
public class medicamentoController {

    private final medicamentoService servicio;

    @PostMapping
    public ResponseEntity<medicamento> crear(@RequestBody medicamentoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.guardar(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<medicamento> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(servicio.obtenerPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<medicamento>> listarTodos() {
        return ResponseEntity.ok(servicio.listarTodos());
    }
}