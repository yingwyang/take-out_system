package com.campus.takeout.mapper;

import com.campus.takeout.entity.Student;
import org.apache.ibatis.annotations.*;

@Mapper
public interface StudentMapper {
    
    @Select("SELECT * FROM student WHERE id = #{id}")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "studentNo", column = "student_no")
    })
    Student selectById(Long id);
    
    @Select("SELECT * FROM student WHERE user_id = #{userId}")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "studentNo", column = "student_no")
    })
    Student selectByUserId(Long userId);
    
    @Insert("INSERT INTO student (user_id, student_no, dormitory) VALUES (#{userId}, #{studentNo}, #{dormitory})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Student student);
    
    @Update("UPDATE student SET student_no = #{studentNo}, dormitory = #{dormitory} WHERE id = #{id}")
    int update(Student student);
}
