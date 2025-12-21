package com.ebusi.mapper;

import com.ebusi.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface UserMapper {
    List<User> findAll();
    User findByUsername(@Param("username") String username);
    User findById(@Param("id") Long id);
    void insert(User user);
    void update(User user);
    void delete(@Param("id") Long id);
}

