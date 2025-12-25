package com.personmis.mapper;

import com.personmis.entity.JobTransfer;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * Job Transfer Mapper
 */
@Mapper
public interface JobTransferMapper {
    
    List<JobTransfer> selectAll();
    
    JobTransfer selectById(@Param("id") Long id);
    
    int insert(JobTransfer jobTransfer);
    
    List<JobTransfer> selectByEmployeeId(@Param("employeeId") Long employeeId);
    
    List<JobTransfer> selectByDateRange(@Param("startDate") String startDate, 
                                       @Param("endDate") String endDate);
}

