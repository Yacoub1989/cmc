package com.example.cmc.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "lab_result", uniqueConstraints = {
        @UniqueConstraint(name = "uk_lab_result_admission", columnNames = "admission_id")
})
@Getter @Setter
public class LabResult {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="admission_id", nullable = false)
    private Long admissionId;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt;

    // 15 paramètres (tu peux renommer comme tu veux)
    private Double glycemie;
    private Double uree;
    private Double creatinine;
    private Double sodium;
    private Double potassium;
    private Double chlore;
    private Double crp;
    private Double troponine;
    private Double hemoglobine;
    private Double leucocytes;
    private Double plaquettes;
    private Double inr;
    private Double tca;
    private Double asat;
    private Double alat;

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
