package com.example.cmc.dto;


import com.example.cmc.dto.IdentiteType;
import com.example.cmc.dto.TypePatient;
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
    private TypePatient typePatient;
}

