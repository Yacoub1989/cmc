package com.example.cmc.dto;

import com.example.cmc.model.Bed;
import lombok.*;

import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BedDashboardDto {
    public Long id;
    public String code;
    public String service;
    public Bed.BedStatus status;

    public String patientNom;
    public String patientPrenom;
    public Long admissionId;
    public LocalDateTime dateSortieEstimee;
}
