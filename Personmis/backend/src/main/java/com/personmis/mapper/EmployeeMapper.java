package com.personmis.mapper;

import com.personmis.entity.Employee;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * Employee Mapper
 */
@Mapper
public interface EmployeeMapper {
    
    List<Employee> selectAll();
    
    Employee selectById(@Param("id") Long id);
    
    int insert(Employee employee);
    
    int update(Employee employee);
    
    int deleteById(@Param("id") Long id);
    
    List<Employee> selectByStatus(@Param("status") String status);
    
    List<Employee> selectByDeptId(@Param("deptId") Long deptId);
    
    List<Employee> selectByDateRange(@Param("startDate") String startDate, 
                                     @Param("endDate") String endDate);
    
    int updateStatus(@Param("id") Long id, @Param("status") String status);
    
    int updateDeptAndPosition(@Param("id") Long id, 
                              @Param("deptId") Long deptId, 
                              @Param("positionId") Long positionId);
}

