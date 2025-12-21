package com.ebusi.service;

import com.ebusi.entity.SystemConfig;
import com.ebusi.mapper.SystemConfigMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SystemConfigService {
    
    @Autowired
    private SystemConfigMapper systemConfigMapper;
    
    public SystemConfig findByKey(String configKey) {
        return systemConfigMapper.findByKey(configKey);
    }
    
    public Integer getStockThreshold() {
        SystemConfig config = systemConfigMapper.findByKey("stock_threshold");
        if (config != null) {
            try {
                return Integer.parseInt(config.getConfigValue());
            } catch (NumberFormatException e) {
                return 10; // 默认值
            }
        }
        return 10; // 默认值
    }
    
    public void setStockThreshold(Integer threshold) {
        SystemConfig config = systemConfigMapper.findByKey("stock_threshold");
        if (config != null) {
            config.setConfigValue(String.valueOf(threshold));
            systemConfigMapper.update(config);
        } else {
            config = new SystemConfig();
            config.setConfigKey("stock_threshold");
            config.setConfigValue(String.valueOf(threshold));
            config.setDescription("库存预警阈值，当商品库存低于此值时提醒管理员");
            systemConfigMapper.insert(config);
        }
    }
}

