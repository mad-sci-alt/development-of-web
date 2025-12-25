package com.personmis.service;

import com.personmis.dto.request.DepartmentRequest;
import com.personmis.entity.Department;
import java.util.List;

/**
 * Department Service Interface
 */
public interface DepartmentService {
    
    List<Department> getAllDepartments();
    
    Department getDepartmentById(Long id);
    
    void addDepartment(DepartmentRequest request);
    
    void updateDepartment(DepartmentRequest request);
    
    void deleteDepartment(Long id);
    
    List<Department> getDepartmentsByParentId(Long parentId);
}

