package com.personmis.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.personmis.dto.request.ResignationRequest;
import com.personmis.entity.Resignation;
import com.personmis.mapper.EmployeeMapper;
import com.personmis.mapper.ResignationMapper;
import com.personmis.service.ResignationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Resignation Service Implementation
 */
@Service
@RequiredArgsConstructor
public class ResignationServiceImpl implements ResignationService {
    
    private final ResignationMapper resignationMapper;
    private final EmployeeMapper employeeMapper;
    
    @Override
    public PageInfo<Resignation> getResignations(Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Resignation> list = resignationMapper.selectAll();
        return new PageInfo<>(list);
    }
    
    @Override
    public Resignation getResignationById(Long id) {
        return resignationMapper.selectById(id);
    }
    
    @Override
    @Transactional
    public void processResignation(ResignationRequest request) {
        // Check if employee exists
        if (employeeMapper.selectById(request.getEmployeeId()) == null) {
            throw new RuntimeException("Employee not found");
        }
        
        // Create resignation record
        Resignation resignation = new Resignation();
        BeanUtils.copyProperties(request, resignation);
        resignationMapper.insert(resignation);
        
        // Update employee status to 'Resigned'
        employeeMapper.updateStatus(request.getEmployeeId(), "Resigned");
    }
    
    @Override
    public List<Resignation> getResignationsByDateRange(String startDate, String endDate) {
        return resignationMapper.selectByDateRange(startDate, endDate);
    }
}

