package com.personmis.mapper;

import com.personmis.entity.Probation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * Probation Mapper
 */
@Mapper
public interface ProbationMapper {
    
    List<Probation> selectAll();
    
    Probation selectById(@Param("id") Long id);
    
    int insert(Probation probation);
    
    int update(Probation probation);
    
    int deleteById(@Param("id") Long id);
    
    List<Probation> selectByEmployeeId(@Param("employeeId") Long employeeId);
    
    Probation selectLatestByEmployeeId(@Param("employeeId") Long employeeId);
}

