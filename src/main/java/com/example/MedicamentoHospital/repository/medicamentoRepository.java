package com.example.MedicamentoHospital.repository;

import com.example.MedicamentoHospital.model.entity.medicamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface medicamentoRepository extends JpaRepository<medicamento, Long> {
}