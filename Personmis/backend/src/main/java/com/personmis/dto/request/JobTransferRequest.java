package com.personmis.dto.request;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * Job Transfer Request DTO
 */
@Data
public class JobTransferRequest {
    private Long id;
    
    @NotNull(message = "Employee ID cannot be empty")
    private Long employeeId;
    
    private Long oldDept;
    private Long newDept;
    private Long oldPos;
    private Long newPos;
    
    @NotNull(message = "Transfer date cannot be empty")
    private LocalDate transferDate;
    
    private String reason;
}

