package com.personmis.mapper;

import com.personmis.entity.Resignation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * Resignation Mapper
 */
@Mapper
public interface ResignationMapper {
    
    List<Resignation> selectAll();
    
    Resignation selectById(@Param("id") Long id);
    
    int insert(Resignation resignation);
    
    List<Resignation> selectByDateRange(@Param("startDate") String startDate, 
                                       @Param("endDate") String endDate);
    
    Resignation selectByEmployeeId(@Param("employeeId") Long employeeId);
}

