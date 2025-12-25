package com.personmis.mapper;

import com.personmis.entity.Position;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * Position Mapper
 */
@Mapper
public interface PositionMapper {
    
    List<Position> selectAll();
    
    Position selectById(@Param("id") Long id);
    
    int insert(Position position);
    
    int update(Position position);
    
    int deleteById(@Param("id") Long id);
}

