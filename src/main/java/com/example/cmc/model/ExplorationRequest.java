package com.example.cmc.model;

import com.example.cmc.dto.ExplorationStatus;
import com.example.cmc.dto.Urgence;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "exploration_request")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class ExplorationRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long admissionId;

    // optionnel mais pratique pour l’affichage direct côté agent
    private String patientNom;

    @ElementCollection
    @CollectionTable(name = "exploration_request_items", joinColumns = @JoinColumn(name = "request_id"))
    @Column(name = "type")
    @Builder.Default
    private List<String> explorations = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private Urgence urgence;

    @Column(columnDefinition = "TEXT")
    private String note;

    @Enumerated(EnumType.STRING)
    private ExplorationStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
        if (status == null) status = ExplorationStatus.DEMANDEE;
        if (urgence == null) urgence = Urgence.NORMAL;
    }

    @PreUpdate
    void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
