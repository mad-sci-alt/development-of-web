package com.personmis.mapper;

import com.personmis.entity.Department;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * Department Mapper
 */
@Mapper
public interface DepartmentMapper {
    
    List<Department> selectAll();
    
    Department selectById(@Param("id") Long id);
    
    int insert(Department department);
    
    int update(Department department);
    
    int deleteById(@Param("id") Long id);
    
    List<Department> selectByParentId(@Param("parentId") Long parentId);
}

