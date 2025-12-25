package com.personmis.service.impl;

import com.personmis.dto.request.DepartmentRequest;
import com.personmis.entity.Department;
import com.personmis.mapper.DepartmentMapper;
import com.personmis.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Department Service Implementation
 */
@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    
    private final DepartmentMapper departmentMapper;
    
    @Override
    public List<Department> getAllDepartments() {
        return departmentMapper.selectAll();
    }
    
    @Override
    public Department getDepartmentById(Long id) {
        return departmentMapper.selectById(id);
    }
    
    @Override
    @Transactional
    public void addDepartment(DepartmentRequest request) {
        Department department = new Department();
        BeanUtils.copyProperties(request, department);
        departmentMapper.insert(department);
    }
    
    @Override
    @Transactional
    public void updateDepartment(DepartmentRequest request) {
        Department department = new Department();
        BeanUtils.copyProperties(request, department);
        departmentMapper.update(department);
    }
    
    @Override
    @Transactional
    public void deleteDepartment(Long id) {
        departmentMapper.deleteById(id);
    }
    
    @Override
    public List<Department> getDepartmentsByParentId(Long parentId) {
        return departmentMapper.selectByParentId(parentId);
    }
}

