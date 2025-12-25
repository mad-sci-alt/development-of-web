package com.personmis.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Employee Entity
 */
@Data
public class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    private String gender;
    private String phone;
    private Long deptId;
    private Long positionId;
    private String status; // Probation, Active, Resigned
    private LocalDate joinDate;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // Join fields (for query results)
    private String deptName;
    private String positionName;
}

