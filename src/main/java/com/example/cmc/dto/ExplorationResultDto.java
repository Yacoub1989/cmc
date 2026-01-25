package com.example.cmc.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class ExplorationResultDto {
    private Long id;
    private Long requestId;
    private String resultText;
    private String videoUrl;
    private LocalDateTime createdAt;
}
