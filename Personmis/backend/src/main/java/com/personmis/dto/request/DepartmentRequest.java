package com.personmis.dto.request;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

/**
 * Department Request DTO
 */
@Data
public class DepartmentRequest {
    private Long id;
    
    @NotBlank(message = "Department name cannot be empty")
    private String name;
    
    private Long parentId;
}

