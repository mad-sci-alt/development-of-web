package com.personmis.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.personmis.dto.request.EmployeeRequest;
import com.personmis.entity.Employee;
import com.personmis.mapper.EmployeeMapper;
import com.personmis.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Employee Service Implementation
 */
@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    
    private final EmployeeMapper employeeMapper;
    
    @Override
    public PageInfo<Employee> getEmployees(Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Employee> list = employeeMapper.selectAll();
        return new PageInfo<>(list);
    }
    
    @Override
    public Employee getEmployeeById(Long id) {
        return employeeMapper.selectById(id);
    }
    
    @Override
    @Transactional
    public void addEmployee(EmployeeRequest request) {
        Employee employee = new Employee();
        BeanUtils.copyProperties(request, employee);
        if (employee.getStatus() == null || employee.getStatus().isEmpty()) {
            employee.setStatus("Probation");
        }
        employeeMapper.insert(employee);
    }
    
    @Override
    @Transactional
    public void updateEmployee(EmployeeRequest request) {
        Employee employee = new Employee();
        BeanUtils.copyProperties(request, employee);
        employeeMapper.update(employee);
    }
    
    @Override
    @Transactional
    public void deleteEmployee(Long id) {
        employeeMapper.deleteById(id);
    }
    
    @Override
    public List<Employee> getEmployeesByStatus(String status) {
        return employeeMapper.selectByStatus(status);
    }
    
    @Override
    public List<Employee> getEmployeesByDeptId(Long deptId) {
        return employeeMapper.selectByDeptId(deptId);
    }
    
    @Override
    public List<Employee> getNewEmployees(String startDate, String endDate) {
        return employeeMapper.selectByDateRange(startDate, endDate);
    }
}

