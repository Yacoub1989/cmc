package com.example.cmc.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "admission", indexes = {
        @Index(name = "idx_adm_patient", columnList = "patient_id"),
        @Index(name = "idx_adm_date", columnList = "dateEntree")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Admission {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @Column(nullable = false, length = 120)
    private String motif;

    private LocalDateTime dateEntree;

    @Column(columnDefinition = "TEXT")
    private String histoireMaladie;

    @Column(columnDefinition = "TEXT")
    private String lit;


    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "admission_facteurs_risque",
            joinColumns = @JoinColumn(name = "admission_id")
    )
    @Column(name = "facteur")
    private List<String> facteursRisque = new ArrayList<>();
    private String ta;
    private String fc;
    private String fr;
    private String spo2;
    private String cardiovasculaire;
    private String examengeneral;
    private String cardiogramme;
    private String conclusion;
    private String decision;

    // dans Admission.java
    private Boolean labRequested;  // demande labo oui/non
    private String labStatus;  // PENDING | DONE

}
