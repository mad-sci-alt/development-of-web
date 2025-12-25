package com.personmis.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Probation Entity
 */
@Data
public class Probation implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private Long employeeId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String result; // Pass, Fail, Extended
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // Join fields
    private String employeeName;
}

