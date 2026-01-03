package com.example.cmc.model;

import jakarta.persistence.*;

//import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDate;

import lombok.*;


@Entity
@Table(name = "patient")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nni;

    @Column(name = "code_patient", nullable = false)
    private String codePatient;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_identite", nullable = false)
    private TypeIdentite typeIdentite;

    private String nom;
    private String prenom;

    @Column(name = "date_naissance")
    private LocalDate dateNaissance;

    @Enumerated(EnumType.STRING)
    private Sexe sexe;

    private String telephone;

    @Column(name = "created_at", insertable = false, updatable = false)
    private Instant createdAt;

    // getters/setters
    // ...
}
