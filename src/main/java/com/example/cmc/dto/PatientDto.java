package com.example.cmc.dto;

import com.example.cmc.model.Sexe;
import com.example.cmc.model.TypeIdentite;

import java.time.LocalDate;

public class PatientDto {
    public Long id;
    public String nni;
    public String codePatient;
    public String nom;
    public String prenom;
    public LocalDate dateNaissance;
    public Sexe sexe;
    public String telephone;
}
