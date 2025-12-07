package com.atzsh.ebusiweb.service.impl;

import com.atzsh.ebusiweb.entity.AdminUser;
import com.atzsh.ebusiweb.mapper.AdminUserMapper;
import com.atzsh.ebusiweb.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminUserMapper adminUserMapper;

    @Override
    public AdminUser login(String username, String password) {
        return adminUserMapper.login(username, password);
    }
}
