package com.personmis.service.impl;

import com.personmis.dto.request.PositionRequest;
import com.personmis.entity.Position;
import com.personmis.mapper.PositionMapper;
import com.personmis.service.PositionService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Position Service Implementation
 */
@Service
@RequiredArgsConstructor
public class PositionServiceImpl implements PositionService {
    
    private final PositionMapper positionMapper;
    
    @Override
    public List<Position> getAllPositions() {
        return positionMapper.selectAll();
    }
    
    @Override
    public Position getPositionById(Long id) {
        return positionMapper.selectById(id);
    }
    
    @Override
    @Transactional
    public void addPosition(PositionRequest request) {
        Position position = new Position();
        BeanUtils.copyProperties(request, position);
        positionMapper.insert(position);
    }
    
    @Override
    @Transactional
    public void updatePosition(PositionRequest request) {
        Position position = new Position();
        BeanUtils.copyProperties(request, position);
        positionMapper.update(position);
    }
    
    @Override
    @Transactional
    public void deletePosition(Long id) {
        positionMapper.deleteById(id);
    }
}

