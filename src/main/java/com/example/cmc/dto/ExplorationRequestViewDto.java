package com.example.cmc.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ExplorationRequestViewDto {
    private Long id;
    private Long admissionId;
    private String patientNom;
    private List<String> explorations;
    private String urgence;
    private String note;
    private String status;
    private LocalDateTime createdAt;

    // ✅ résultat (si existe)
    private String resultText;
    private String videoUrl;
}
