package com.example.MedicamentoHospital.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "medicamentos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class medicamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMedicamento;

    private String nombre;          // Ej: "Tapsin"
    private String principioActivo; // Ej: "Paracetamol 500mg"
    private String formato;         // Ej: "Comprimidos", "Jarabe", "Inyección"
    private Integer stock;          // Ej: 150
}