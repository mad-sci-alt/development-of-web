package com.personmis.controller;

import com.github.pagehelper.PageInfo;
import com.personmis.common.PageResult;
import com.personmis.common.Result;
import com.personmis.dto.request.ProbationRequest;
import com.personmis.entity.Probation;
import com.personmis.service.ProbationService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Probation Controller
 */
@RestController
@RequestMapping("/api/probations")
@RequiredArgsConstructor
public class ProbationController {
    
    private final ProbationService probationService;
    
    @GetMapping
    public Result<PageResult<Probation>> getProbations(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Probation> pageInfo = probationService.getProbations(pageNum, pageSize);
        PageResult<Probation> pageResult = PageResult.of(pageInfo.getTotal(), pageInfo.getList());
        return Result.success(pageResult);
    }
    
    @GetMapping("/{id}")
    public Result<Probation> getProbationById(@PathVariable Long id) {
        return Result.success(probationService.getProbationById(id));
    }
    
    @PostMapping
    public Result<Void> addProbation(@Validated @RequestBody ProbationRequest request) {
        probationService.addProbation(request);
        return Result.success();
    }
    
    @PutMapping
    public Result<Void> updateProbation(@Validated @RequestBody ProbationRequest request) {
        probationService.updateProbation(request);
        return Result.success();
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteProbation(@PathVariable Long id) {
        probationService.deleteProbation(id);
        return Result.success();
    }
    
    @GetMapping("/employee/{employeeId}")
    public Result<List<Probation>> getProbationsByEmployeeId(@PathVariable Long employeeId) {
        return Result.success(probationService.getProbationsByEmployeeId(employeeId));
    }
}

