package com.example.MedicamentoHospital.service;

import com.example.MedicamentoHospital.dto.request.medicamentoRequestDTO;
import com.example.MedicamentoHospital.exception.ResourcesNotFoundException;
import com.example.MedicamentoHospital.model.entity.medicamento;
import com.example.MedicamentoHospital.repository.medicamentoRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class medicamentoService {

    private final medicamentoRepository repositorio;

    public medicamento guardar(medicamentoRequestDTO dto) {
        medicamento nuevaEntidad = medicamento.builder()
                .nombre(dto.getNombre())
                .principioActivo(dto.getPrincipioActivo())
                .formato(dto.getFormato())
                .stock(dto.getStock())
                .build();
                
        return repositorio.save(nuevaEntidad);
    }

    public medicamento obtenerPorId(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new ResourcesNotFoundException("No se encontró el medicamento con ID: " + id));
    }

    public List<medicamento> listarTodos() {
        return repositorio.findAll();
    }
}