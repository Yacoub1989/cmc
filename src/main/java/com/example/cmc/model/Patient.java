package com.example.cmc.model;

import com.example.cmc.dto.IdentiteType;
import com.example.cmc.dto.TypePatient;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "patient", indexes = {
        @Index(name = "idx_patient_nni", columnList = "nni", unique = true),
        @Index(name = "idx_patient_code", columnList = "codePatient", unique = true)
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Patient {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20, unique = true)
    private String nni;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IdentiteType typeIdentite;

    @Column(nullable = false, length = 30, unique = true)
    private String codePatient;

    @Column(nullable = false, length = 80)
    private String nom;

    @Column(nullable = false, length = 80)
    private String prenom;

    private LocalDate dateNaissance;

    @Column(length = 30)
    private String telephone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypePatient typePatient;



}
