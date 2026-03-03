package com.campus.takeout.mapper;

import com.campus.takeout.entity.Delivery;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeliveryMapper {
    
    @Select("SELECT * FROM delivery WHERE id = #{id}")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "workNo", column = "work_no"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "deliveryCount", column = "delivery_count")
    })
    Delivery selectById(Long id);
    
    @Select("SELECT * FROM delivery WHERE user_id = #{userId}")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "workNo", column = "work_no"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "deliveryCount", column = "delivery_count")
    })
    Delivery selectByUserId(Long userId);
    
    @Select("SELECT * FROM delivery WHERE status = 1")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "workNo", column = "work_no"),
        @Result(property = "idCard", column = "id_card"),
        @Result(property = "deliveryCount", column = "delivery_count")
    })
    List<Delivery> selectAllActive();
    
    @Insert("INSERT INTO delivery (user_id, work_no, id_card, status) VALUES (#{userId}, #{workNo}, #{idCard}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Delivery delivery);
    
    @Update("UPDATE delivery SET work_no = #{workNo}, id_card = #{idCard}, status = #{status} WHERE id = #{id}")
    int update(Delivery delivery);
    
    @Update("UPDATE delivery SET delivery_count = delivery_count + 1 WHERE id = #{id}")
    int incrementDeliveryCount(Long id);
}
