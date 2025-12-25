package com.personmis.service;

import com.personmis.dto.request.PositionRequest;
import com.personmis.entity.Position;
import java.util.List;

/**
 * Position Service Interface
 */
public interface PositionService {
    
    List<Position> getAllPositions();
    
    Position getPositionById(Long id);
    
    void addPosition(PositionRequest request);
    
    void updatePosition(PositionRequest request);
    
    void deletePosition(Long id);
}

