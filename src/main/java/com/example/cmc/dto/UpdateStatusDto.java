package com.example.cmc.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class UpdateStatusDto {
    private String status; // TERMINEE / EN_COURS / ...
}

