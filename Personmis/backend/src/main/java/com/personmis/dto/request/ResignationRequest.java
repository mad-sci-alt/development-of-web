package com.personmis.dto.request;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * Resignation Request DTO
 */
@Data
public class ResignationRequest {
    private Long id;
    
    @NotNull(message = "Employee ID cannot be empty")
    private Long employeeId;
    
    private String reason;
    
    @NotNull(message = "Resignation date cannot be empty")
    private LocalDate resignDate;
}

