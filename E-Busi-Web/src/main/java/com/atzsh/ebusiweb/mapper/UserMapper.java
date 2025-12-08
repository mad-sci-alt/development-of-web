package com.atzsh.ebusiweb.mapper;

import com.atzsh.ebusiweb.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
    @Select("SELECT * FROM `user` WHERE username = #{username} AND password = #{password}")
    User login(@Param("username") String username, @Param("password") String password);

    @Select("SELECT * FROM `user` WHERE username = #{username}")
    User findByUsername(String username);

    @Insert("INSERT INTO `user` (username, password, email, phone) VALUES (#{username}, #{password}, #{email}, #{phone})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    @Select("SELECT * FROM `user` WHERE username LIKE CONCAT('%', #{username}, '%')")
    List<User> searchUsers(@Param("username") String username);
    
    @Select("SELECT * FROM `user`")
    List<User> findAll();

    @Delete("DELETE FROM `user` WHERE id = #{id}")
    int deleteUser(Integer id);
}
