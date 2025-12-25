package com.personmis.controller;

import com.github.pagehelper.PageInfo;
import com.personmis.common.PageResult;
import com.personmis.common.Result;
import com.personmis.dto.request.ResignationRequest;
import com.personmis.entity.Resignation;
import com.personmis.service.ResignationService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * Resignation Controller
 */
@RestController
@RequestMapping("/api/resignations")
@RequiredArgsConstructor
public class ResignationController {
    
    private final ResignationService resignationService;
    
    @GetMapping
    public Result<PageResult<Resignation>> getResignations(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Resignation> pageInfo = resignationService.getResignations(pageNum, pageSize);
        PageResult<Resignation> pageResult = PageResult.of(pageInfo.getTotal(), pageInfo.getList());
        return Result.success(pageResult);
    }
    
    @GetMapping("/{id}")
    public Result<Resignation> getResignationById(@PathVariable Long id) {
        return Result.success(resignationService.getResignationById(id));
    }
    
    @PostMapping("/process")
    public Result<Void> processResignation(@Validated @RequestBody ResignationRequest request) {
        resignationService.processResignation(request);
        return Result.success();
    }
}

