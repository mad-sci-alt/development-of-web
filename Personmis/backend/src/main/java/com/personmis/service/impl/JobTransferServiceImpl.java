package com.personmis.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.personmis.dto.request.JobTransferRequest;
import com.personmis.entity.Employee;
import com.personmis.entity.JobTransfer;
import com.personmis.mapper.EmployeeMapper;
import com.personmis.mapper.JobTransferMapper;
import com.personmis.service.JobTransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Job Transfer Service Implementation
 */
@Service
@RequiredArgsConstructor
public class JobTransferServiceImpl implements JobTransferService {
    
    private final JobTransferMapper jobTransferMapper;
    private final EmployeeMapper employeeMapper;
    
    @Override
    public PageInfo<JobTransfer> getJobTransfers(Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<JobTransfer> list = jobTransferMapper.selectAll();
        return new PageInfo<>(list);
    }
    
    @Override
    public JobTransfer getJobTransferById(Long id) {
        return jobTransferMapper.selectById(id);
    }
    
    @Override
    @Transactional
    public void addJobTransfer(JobTransferRequest request) {
        // Get current employee info
        Employee employee = employeeMapper.selectById(request.getEmployeeId());
        if (employee == null) {
            throw new RuntimeException("Employee not found");
        }
        
        // Create transfer record with old values
        JobTransfer jobTransfer = new JobTransfer();
        BeanUtils.copyProperties(request, jobTransfer);
        jobTransfer.setOldDept(employee.getDeptId());
        jobTransfer.setOldPos(employee.getPositionId());
        
        // Insert transfer record
        jobTransferMapper.insert(jobTransfer);
        
        // Update employee's current dept and position
        employeeMapper.updateDeptAndPosition(
            request.getEmployeeId(),
            request.getNewDept(),
            request.getNewPos()
        );
    }
    
    @Override
    public List<JobTransfer> getJobTransfersByEmployeeId(Long employeeId) {
        return jobTransferMapper.selectByEmployeeId(employeeId);
    }
    
    @Override
    public List<JobTransfer> getJobTransfersByDateRange(String startDate, String endDate) {
        return jobTransferMapper.selectByDateRange(startDate, endDate);
    }
}

