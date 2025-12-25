package com.personmis.controller;

import com.github.pagehelper.PageInfo;
import com.personmis.common.PageResult;
import com.personmis.common.Result;
import com.personmis.dto.request.ReportQueryRequest;
import com.personmis.entity.Employee;
import com.personmis.entity.JobTransfer;
import com.personmis.entity.Resignation;
import com.personmis.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * Report Controller
 */
@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {
    
    private final ReportService reportService;
    
    @GetMapping("/new-employees")
    public Result<PageResult<Employee>> getNewEmployeeReport(ReportQueryRequest request) {
        if (request.getPageNum() == null) request.setPageNum(1);
        if (request.getPageSize() == null) request.setPageSize(10);
        
        PageInfo<Employee> pageInfo = reportService.getNewEmployeeReport(request);
        PageResult<Employee> pageResult = PageResult.of(pageInfo.getTotal(), pageInfo.getList());
        return Result.success(pageResult);
    }
    
    @GetMapping("/resigned-employees")
    public Result<PageResult<Resignation>> getResignedEmployeeReport(ReportQueryRequest request) {
        if (request.getPageNum() == null) request.setPageNum(1);
        if (request.getPageSize() == null) request.setPageSize(10);
        
        PageInfo<Resignation> pageInfo = reportService.getResignedEmployeeReport(request);
        PageResult<Resignation> pageResult = PageResult.of(pageInfo.getTotal(), pageInfo.getList());
        return Result.success(pageResult);
    }
    
    @GetMapping("/job-transfers")
    public Result<PageResult<JobTransfer>> getJobTransferReport(ReportQueryRequest request) {
        if (request.getPageNum() == null) request.setPageNum(1);
        if (request.getPageSize() == null) request.setPageSize(10);
        
        PageInfo<JobTransfer> pageInfo = reportService.getJobTransferReport(request);
        PageResult<JobTransfer> pageResult = PageResult.of(pageInfo.getTotal(), pageInfo.getList());
        return Result.success(pageResult);
    }
}

