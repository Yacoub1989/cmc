package com.example.cmc.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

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
}
