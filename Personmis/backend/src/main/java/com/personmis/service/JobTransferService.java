package com.personmis.service;

import com.github.pagehelper.PageInfo;
import com.personmis.dto.request.JobTransferRequest;
import com.personmis.entity.JobTransfer;
import java.util.List;

/**
 * Job Transfer Service Interface
 */
public interface JobTransferService {
    
    PageInfo<JobTransfer> getJobTransfers(Integer pageNum, Integer pageSize);
    
    JobTransfer getJobTransferById(Long id);
    
    void addJobTransfer(JobTransferRequest request);
    
    List<JobTransfer> getJobTransfersByEmployeeId(Long employeeId);
    
    List<JobTransfer> getJobTransfersByDateRange(String startDate, String endDate);
}

