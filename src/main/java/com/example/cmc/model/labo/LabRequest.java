package com.example.cmc.model.labo;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "lab_request")
public class LabRequest {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Liens cliniques (tu peux garder patientId seulement si tu veux simple)
    @Column(nullable = false)
    private Long patientId;

    private Long admissionId;

    // username du docteur qui a demandé (simple et robuste)
    @Column(nullable = false)
    private String requestedBy;

    // Liste des examens demandés (texte ou JSON string)
    @Column(columnDefinition = "TEXT", nullable = false)
    private String tests;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LabStatus status = LabStatus.PENDING;

    // Résultats
    @Column(columnDefinition = "TEXT")
    private String resultText;

    // Optionnel: JSON string de résultats structurés
    @Column(columnDefinition = "TEXT")
    private String resultValuesJson;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();

    public LabRequest() {}

    @PreUpdate
    public void preUpdate() { this.updatedAt = LocalDateTime.now(); }

    // getters/setters
    public Long getId() { return id; }
    public Long getPatientId() { return patientId; }
    public Long getAdmissionId() { return admissionId; }
    public String getRequestedBy() { return requestedBy; }
    public String getTests() { return tests; }
    public LabStatus getStatus() { return status; }
    public String getResultText() { return resultText; }
    public String getResultValuesJson() { return resultValuesJson; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    public void setId(Long id) { this.id = id; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public void setAdmissionId(Long admissionId) { this.admissionId = admissionId; }
    public void setRequestedBy(String requestedBy) { this.requestedBy = requestedBy; }
    public void setTests(String tests) { this.tests = tests; }
    public void setStatus(LabStatus status) { this.status = status; }
    public void setResultText(String resultText) { this.resultText = resultText; }
    public void setResultValuesJson(String resultValuesJson) { this.resultValuesJson = resultValuesJson; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
