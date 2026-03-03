package com.campus.takeout.mapper;

import com.campus.takeout.entity.Admin;
import org.apache.ibatis.annotations.*;

@Mapper
public interface AdminMapper {
    
    @Select("SELECT * FROM admin WHERE id = #{id}")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "adminLevel", column = "admin_level")
    })
    Admin selectById(Long id);
    
    @Select("SELECT * FROM admin WHERE user_id = #{userId}")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "adminLevel", column = "admin_level")
    })
    Admin selectByUserId(Long userId);
    
    @Insert("INSERT INTO admin (user_id, admin_level) VALUES (#{userId}, #{adminLevel})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Admin admin);
    
    @Update("UPDATE admin SET admin_level = #{adminLevel} WHERE id = #{id}")
    int update(Admin admin);
}
