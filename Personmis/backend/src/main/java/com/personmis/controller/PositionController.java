package com.personmis.controller;

import com.personmis.common.Result;
import com.personmis.dto.request.PositionRequest;
import com.personmis.entity.Position;
import com.personmis.service.PositionService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Position Controller
 */
@RestController
@RequestMapping("/api/positions")
@RequiredArgsConstructor
public class PositionController {
    
    private final PositionService positionService;
    
    @GetMapping
    public Result<List<Position>> getAllPositions() {
        return Result.success(positionService.getAllPositions());
    }
    
    @GetMapping("/{id}")
    public Result<Position> getPositionById(@PathVariable Long id) {
        return Result.success(positionService.getPositionById(id));
    }
    
    @PostMapping
    public Result<Void> addPosition(@Validated @RequestBody PositionRequest request) {
        positionService.addPosition(request);
        return Result.success();
    }
    
    @PutMapping
    public Result<Void> updatePosition(@Validated @RequestBody PositionRequest request) {
        positionService.updatePosition(request);
        return Result.success();
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deletePosition(@PathVariable Long id) {
        positionService.deletePosition(id);
        return Result.success();
    }
}

