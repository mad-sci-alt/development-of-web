package com.personmis.service;

import com.github.pagehelper.PageInfo;
import com.personmis.dto.request.ReportQueryRequest;
import com.personmis.entity.Employee;
import com.personmis.entity.JobTransfer;
import com.personmis.entity.Resignation;
import java.util.List;

/**
 * Report Service Interface
 */
public interface ReportService {
    
    PageInfo<Employee> getNewEmployeeReport(ReportQueryRequest request);
    
    PageInfo<Resignation> getResignedEmployeeReport(ReportQueryRequest request);
    
    PageInfo<JobTransfer> getJobTransferReport(ReportQueryRequest request);
}

