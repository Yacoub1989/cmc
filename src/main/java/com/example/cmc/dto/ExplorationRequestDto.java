package com.example.cmc.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class ExplorationRequestDto {
    private Long id;
    private Long admissionId;
    private String patientNom;
    private List<String> explorations;
    private String urgence;   // NORMAL/URGENT
    private String note;
    private String status;    // DEMANDEE/EN_COURS/TERMINEE
    private LocalDateTime createdAt;
}
