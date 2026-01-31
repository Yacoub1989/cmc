package com.example.cmc.dto;

import lombok.Data;

@Data
public class LabResultDTO {
    private Long admissionId;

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
}
