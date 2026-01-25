package com.example.cmc.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "exploration_result")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class ExplorationResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 1 résultat final par demande (simple)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "request_id", nullable = false, unique = true)
    private com.example.cmc.model.ExplorationRequest request;

    @Column(columnDefinition = "TEXT")
    private String resultText;

    // URL ou chemin du fichier vidéo
    private String videoUrl;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
    }

    @PreUpdate
    void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
