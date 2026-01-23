package com.example.cmc.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdmissionDto {
    private Long id;
    private Long patientId;
    private String motif;
    private LocalDateTime dateEntree;
    private String histoireMaladie;
    private String patientNom;
    private String lit;
    private List<String> facteursRisque;
    private String ta;
    private String fc;
    private String fr;
    private String spo2;
    private String cardiovasculaire;
    private String examengeneral;
    private String cardiogramme;
    private String conclusion;
    private String decision;
}


