package com.personmis.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Resignation Entity
 */
@Data
public class Resignation implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private Long employeeId;
    private String reason;
    private LocalDate resignDate;
    private LocalDateTime createTime;

    // Join fields
    private String employeeName;
    private String deptName;
    private String positionName;
}

