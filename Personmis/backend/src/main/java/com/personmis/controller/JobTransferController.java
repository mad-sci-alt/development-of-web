package com.personmis.controller;

import com.github.pagehelper.PageInfo;
import com.personmis.common.PageResult;
import com.personmis.common.Result;
import com.personmis.dto.request.JobTransferRequest;
import com.personmis.entity.JobTransfer;
import com.personmis.service.JobTransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Job Transfer Controller
 */
@RestController
@RequestMapping("/api/job-transfers")
@RequiredArgsConstructor
public class JobTransferController {
    
    private final JobTransferService jobTransferService;
    
    @GetMapping
    public Result<PageResult<JobTransfer>> getJobTransfers(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<JobTransfer> pageInfo = jobTransferService.getJobTransfers(pageNum, pageSize);
        PageResult<JobTransfer> pageResult = PageResult.of(pageInfo.getTotal(), pageInfo.getList());
        return Result.success(pageResult);
    }
    
    @GetMapping("/{id}")
    public Result<JobTransfer> getJobTransferById(@PathVariable Long id) {
        return Result.success(jobTransferService.getJobTransferById(id));
    }
    
    @PostMapping
    public Result<Void> addJobTransfer(@Validated @RequestBody JobTransferRequest request) {
        jobTransferService.addJobTransfer(request);
        return Result.success();
    }
    
    @GetMapping("/employee/{employeeId}")
    public Result<List<JobTransfer>> getJobTransfersByEmployeeId(@PathVariable Long employeeId) {
        return Result.success(jobTransferService.getJobTransfersByEmployeeId(employeeId));
    }
}

