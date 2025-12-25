package com.personmis.controller;

import com.github.pagehelper.PageInfo;
import com.personmis.common.PageResult;
import com.personmis.common.Result;
import com.personmis.dto.request.EmployeeRequest;
import com.personmis.entity.Employee;
import com.personmis.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Employee Controller
 */
@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {
    
    private final EmployeeService employeeService;
    
    @GetMapping
    public Result<PageResult<Employee>> getEmployees(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Employee> pageInfo = employeeService.getEmployees(pageNum, pageSize);
        PageResult<Employee> pageResult = PageResult.of(pageInfo.getTotal(), pageInfo.getList());
        return Result.success(pageResult);
    }
    
    @GetMapping("/{id}")
    public Result<Employee> getEmployeeById(@PathVariable Long id) {
        return Result.success(employeeService.getEmployeeById(id));
    }
    
    @PostMapping
    public Result<Void> addEmployee(@Validated @RequestBody EmployeeRequest request) {
        employeeService.addEmployee(request);
        return Result.success();
    }
    
    @PutMapping
    public Result<Void> updateEmployee(@Validated @RequestBody EmployeeRequest request) {
        employeeService.updateEmployee(request);
        return Result.success();
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return Result.success();
    }
    
    @GetMapping("/status/{status}")
    public Result<List<Employee>> getEmployeesByStatus(@PathVariable String status) {
        return Result.success(employeeService.getEmployeesByStatus(status));
    }
    
    @GetMapping("/dept/{deptId}")
    public Result<List<Employee>> getEmployeesByDeptId(@PathVariable Long deptId) {
        return Result.success(employeeService.getEmployeesByDeptId(deptId));
    }
}

