package com.example.cmc.model;

//import javax.persistence.*;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "admission")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Admission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @Column(name = "date_admission", nullable = false)
    private LocalDateTime dateAdmission;

    private String service;

    @Column(name = "motif_admission")
    private String motifAdmission;

    @Enumerated(EnumType.STRING)
    private StatutAdmission statut;

    @Column(name = "created_at", insertable = false, updatable = false)
    private Instant createdAt;

    // getters/setters
    // ...
}
