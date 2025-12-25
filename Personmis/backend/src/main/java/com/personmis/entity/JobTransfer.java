package com.personmis.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Job Transfer Entity
 */
@Data
public class JobTransfer implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private Long employeeId;
    private Long oldDept;
    private Long newDept;
    private Long oldPos;
    private Long newPos;
    private LocalDate transferDate;
    private String reason;
    private LocalDateTime createTime;

    // Join fields
    private String employeeName;
    private String oldDeptName;
    private String newDeptName;
    private String oldPosName;
    private String newPosName;
}

