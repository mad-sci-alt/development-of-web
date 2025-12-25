package com.personmis.service;

import com.github.pagehelper.PageInfo;
import com.personmis.dto.request.EmployeeRequest;
import com.personmis.entity.Employee;
import java.util.List;

/**
 * Employee Service Interface
 */
public interface EmployeeService {
    
    PageInfo<Employee> getEmployees(Integer pageNum, Integer pageSize);
    
    Employee getEmployeeById(Long id);
    
    void addEmployee(EmployeeRequest request);
    
    void updateEmployee(EmployeeRequest request);
    
    void deleteEmployee(Long id);
    
    List<Employee> getEmployeesByStatus(String status);
    
    List<Employee> getEmployeesByDeptId(Long deptId);
    
    List<Employee> getNewEmployees(String startDate, String endDate);
}

