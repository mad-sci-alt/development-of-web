package com.ebusi.mapper;

import com.ebusi.entity.SystemConfig;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface SystemConfigMapper {
    SystemConfig findByKey(@Param("configKey") String configKey);
    void insert(SystemConfig config);
    void update(SystemConfig config);
}

