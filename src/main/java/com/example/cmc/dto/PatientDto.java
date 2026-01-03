package com.example.cmc.dto;


import com.example.cmc.model.Patient.IdentiteType;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientDto {
    private Long id;
    private String nni;
    private IdentiteType typeIdentite;
    private String codePatient;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String telephone;
}

