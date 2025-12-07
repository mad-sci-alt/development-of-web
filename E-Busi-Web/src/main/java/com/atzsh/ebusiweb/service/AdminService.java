package com.atzsh.ebusiweb.service;

import com.atzsh.ebusiweb.entity.AdminUser;

public interface AdminService {
    AdminUser login(String username, String password);
}
