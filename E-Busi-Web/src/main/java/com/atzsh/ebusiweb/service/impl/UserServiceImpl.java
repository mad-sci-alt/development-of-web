package com.atzsh.ebusiweb.service.impl;

import com.atzsh.ebusiweb.entity.User;
import com.atzsh.ebusiweb.mapper.UserMapper;
import com.atzsh.ebusiweb.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User login(String username, String password) {
        return userMapper.login(username, password);
    }

    @Override
    public boolean register(User user) {
        if (userMapper.findByUsername(user.getUsername()) != null) {
            return false;
        }
        return userMapper.insert(user) > 0;
    }

    @Override
    public List<User> searchUsers(String username) {
        return userMapper.searchUsers(username);
    }
    
    @Override
    public List<User> findAll() {
        return userMapper.findAll();
    }

    @Override
    public int deleteUser(Integer id) {
        return userMapper.deleteUser(id);
    }
}
