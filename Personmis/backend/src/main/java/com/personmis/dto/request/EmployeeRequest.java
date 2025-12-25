package com.personmis.dto.request;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

/**
 * Employee Request DTO
 */
@Data
public class EmployeeRequest {
    private Long id;
    
    @NotBlank(message = "Employee name cannot be empty")
    private String name;
    
    private String gender;
    private String phone;
    private Long deptId;
    private Long positionId;
    private String status;
    private LocalDate joinDate;
}

