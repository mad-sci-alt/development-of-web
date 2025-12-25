package com.personmis.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.personmis.dto.request.ReportQueryRequest;
import com.personmis.entity.Employee;
import com.personmis.entity.JobTransfer;
import com.personmis.entity.Resignation;
import com.personmis.mapper.EmployeeMapper;
import com.personmis.mapper.JobTransferMapper;
import com.personmis.mapper.ResignationMapper;
import com.personmis.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Report Service Implementation
 */
@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {
    
    private final EmployeeMapper employeeMapper;
    private final ResignationMapper resignationMapper;
    private final JobTransferMapper jobTransferMapper;
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    @Override
    public PageInfo<Employee> getNewEmployeeReport(ReportQueryRequest request) {
        PageHelper.startPage(request.getPageNum(), request.getPageSize());
        
        String startDate = request.getStartDate() != null ? 
            request.getStartDate().format(DATE_FORMATTER) : null;
        String endDate = request.getEndDate() != null ? 
            request.getEndDate().format(DATE_FORMATTER) : null;
        
        List<Employee> list = employeeMapper.selectByDateRange(startDate, endDate);
        return new PageInfo<>(list);
    }
    
    @Override
    public PageInfo<Resignation> getResignedEmployeeReport(ReportQueryRequest request) {
        PageHelper.startPage(request.getPageNum(), request.getPageSize());
        
        String startDate = request.getStartDate() != null ? 
            request.getStartDate().format(DATE_FORMATTER) : null;
        String endDate = request.getEndDate() != null ? 
            request.getEndDate().format(DATE_FORMATTER) : null;
        
        List<Resignation> list = resignationMapper.selectByDateRange(startDate, endDate);
        return new PageInfo<>(list);
    }
    
    @Override
    public PageInfo<JobTransfer> getJobTransferReport(ReportQueryRequest request) {
        PageHelper.startPage(request.getPageNum(), request.getPageSize());
        
        String startDate = request.getStartDate() != null ? 
            request.getStartDate().format(DATE_FORMATTER) : null;
        String endDate = request.getEndDate() != null ? 
            request.getEndDate().format(DATE_FORMATTER) : null;
        
        List<JobTransfer> list = jobTransferMapper.selectByDateRange(startDate, endDate);
        return new PageInfo<>(list);
    }
}

