package com.personmis.controller;

import com.personmis.common.Result;
import com.personmis.dto.request.DepartmentRequest;
import com.personmis.entity.Department;
import com.personmis.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Department Controller
 */
@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {
    
    private final DepartmentService departmentService;
    
    @GetMapping
    public Result<List<Department>> getAllDepartments() {
        return Result.success(departmentService.getAllDepartments());
    }
    
    @GetMapping("/{id}")
    public Result<Department> getDepartmentById(@PathVariable Long id) {
        return Result.success(departmentService.getDepartmentById(id));
    }
    
    @PostMapping
    public Result<Void> addDepartment(@Validated @RequestBody DepartmentRequest request) {
        departmentService.addDepartment(request);
        return Result.success();
    }
    
    @PutMapping
    public Result<Void> updateDepartment(@Validated @RequestBody DepartmentRequest request) {
        departmentService.updateDepartment(request);
        return Result.success();
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return Result.success();
    }
    
    @GetMapping("/parent/{parentId}")
    public Result<List<Department>> getDepartmentsByParentId(@PathVariable Long parentId) {
        return Result.success(departmentService.getDepartmentsByParentId(parentId));
    }
}

