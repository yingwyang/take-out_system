package com.campus.takeout.mapper;

import com.campus.takeout.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
    
    @Select("SELECT * FROM user WHERE id = #{id}")
    User selectById(Long id);
    
    @Select("SELECT * FROM user WHERE username = #{username}")
    User selectByUsername(String username);
    
    @Select("SELECT * FROM user WHERE phone = #{phone}")
    User selectByPhone(String phone);
    
    @Select("SELECT * FROM user WHERE role = #{role}")
    List<User> selectByRole(String role);
    
    @Select("SELECT * FROM user")
    List<User> selectAll();
    
    @Select("SELECT * FROM user WHERE status = #{status}")
    List<User> selectByStatus(Integer status);
    
    @Insert("INSERT INTO user (username, password, role, real_name, phone, email, avatar, status) " +
            "VALUES (#{username}, #{password}, #{role}, #{realName}, #{phone}, #{email}, #{avatar}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);
    
    @Update("UPDATE user SET username = #{username}, password = #{password}, real_name = #{realName}, " +
            "phone = #{phone}, email = #{email}, avatar = #{avatar}, status = #{status} WHERE id = #{id}")
    int update(User user);
    
    @Update("UPDATE user SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
    
    @Delete("DELETE FROM user WHERE id = #{id}")
    int deleteById(Long id);
}
