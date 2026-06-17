package com.example.MedicamentoHospital.dto.request;

import lombok.Data;

@Data
public class medicamentoRequestDTO {
    private String nombre;
    private String principioActivo;
    private String formato;
    private Integer stock;
}