package com.atzsh.ebusiweb.mapper;

import com.atzsh.ebusiweb.entity.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper {
    @Select("SELECT * FROM `user` WHERE username = #{username} AND password = #{password}")
    User login(@Param("username") String username, @Param("password") String password);

    @Select("SELECT * FROM `user` WHERE username LIKE CONCAT('%', #{username}, '%')")
    List<User> searchUsers(@Param("username") String username);
    
    @Select("SELECT * FROM `user`")
    List<User> findAll();

    @Delete("DELETE FROM `user` WHERE id = #{id}")
    int deleteUser(Integer id);
}
