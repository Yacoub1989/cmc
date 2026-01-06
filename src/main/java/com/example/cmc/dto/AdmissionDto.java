package com.example.cmc.dto;

import lombok.*;

import java.time.LocalDateTime;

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
}


