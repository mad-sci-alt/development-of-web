package com.atzsh.ebusiweb.service;

import com.atzsh.ebusiweb.entity.User;
import java.util.List;

public interface UserService {
    User login(String username, String password);
    List<User> searchUsers(String username);
    List<User> findAll();
    int deleteUser(Integer id);
}
