package com.ebusi.service;

import com.ebusi.entity.User;
import com.ebusi.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    public List<User> findAll() {
        return userMapper.findAll();
    }
    
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }
    
    public User findById(Long id) {
        return userMapper.findById(id);
    }
    
    public void register(User user) {
        user.setRole("USER");
        userMapper.insert(user);
    }
    
    public void update(User user) {
        userMapper.update(user);
    }
    
    public void delete(Long id) {
        userMapper.delete(id);
    }
}

