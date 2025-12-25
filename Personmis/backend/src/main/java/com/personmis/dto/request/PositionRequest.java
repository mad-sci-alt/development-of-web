package com.personmis.dto.request;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

/**
 * Position Request DTO
 */
@Data
public class PositionRequest {
    private Long id;
    
    @NotBlank(message = "Position name cannot be empty")
    private String name;
    
    private String level;
}

