package com.example.cmc.dto;

import com.example.cmc.model.StatutAdmission;

import java.time.LocalDateTime;

public class AdmissionDto {
    public Long id;
    public Long patientId;
    public String patientNom;   // optionnel pour affichage
    public String patientPrenom;
    public LocalDateTime dateAdmission;
    public String service;
    public String motifAdmission;
    public StatutAdmission statut;
}

