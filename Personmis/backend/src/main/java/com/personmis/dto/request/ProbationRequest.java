package com.personmis.dto.request;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * Probation Request DTO
 */
@Data
public class ProbationRequest {
    private Long id;
    
    @NotNull(message = "Employee ID cannot be empty")
    private Long employeeId;
    
    @NotNull(message = "Start date cannot be empty")
    private LocalDate startDate;
    
    @NotNull(message = "End date cannot be empty")
    private LocalDate endDate;
    
    private String result;
    private String remark;
}

