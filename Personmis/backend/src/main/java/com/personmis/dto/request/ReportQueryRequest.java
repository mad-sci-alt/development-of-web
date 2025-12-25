package com.personmis.dto.request;

import lombok.Data;
import java.time.LocalDate;

/**
 * Report Query Request DTO
 */
@Data
public class ReportQueryRequest {
    private LocalDate startDate;
    private LocalDate endDate;
    private Long deptId;
    private Integer pageNum = 1;
    private Integer pageSize = 10;
}

