package com.atzsh.ebusiweb.mapper;

import com.atzsh.ebusiweb.entity.AdminUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AdminUserMapper {
    @Select("SELECT * FROM admin_user WHERE username = #{username} AND password = #{password}")
    AdminUser login(@Param("username") String username, @Param("password") String password);
}
