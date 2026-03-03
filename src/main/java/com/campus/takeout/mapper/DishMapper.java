package com.campus.takeout.mapper;

import com.campus.takeout.entity.Dish;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DishMapper {
    
    @Select("SELECT * FROM dish WHERE id = #{id}")
    @Results({
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "dishName", column = "dish_name"),
        @Result(property = "dishDesc", column = "dish_desc"),
        @Result(property = "originalPrice", column = "original_price"),
        @Result(property = "dishImage", column = "dish_image"),
        @Result(property = "salesCount", column = "sales_count"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "updateTime", column = "update_time")
    })
    Dish selectById(Long id);
    
    @Select("SELECT * FROM dish WHERE shop_id = #{shopId}")
    @Results({
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "dishName", column = "dish_name"),
        @Result(property = "dishDesc", column = "dish_desc"),
        @Result(property = "originalPrice", column = "original_price"),
        @Result(property = "dishImage", column = "dish_image"),
        @Result(property = "salesCount", column = "sales_count"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "updateTime", column = "update_time")
    })
    List<Dish> selectByShopId(Long shopId);
    
    @Select("SELECT * FROM dish WHERE status = 1")
    @Results({
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "dishName", column = "dish_name"),
        @Result(property = "dishDesc", column = "dish_desc"),
        @Result(property = "originalPrice", column = "original_price"),
        @Result(property = "dishImage", column = "dish_image"),
        @Result(property = "salesCount", column = "sales_count"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "updateTime", column = "update_time")
    })
    List<Dish> selectAllActive();
    
    @Select("SELECT * FROM dish WHERE shop_id = #{shopId} AND status = 1")
    @Results({
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "dishName", column = "dish_name"),
        @Result(property = "dishDesc", column = "dish_desc"),
        @Result(property = "originalPrice", column = "original_price"),
        @Result(property = "dishImage", column = "dish_image"),
        @Result(property = "salesCount", column = "sales_count"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "updateTime", column = "update_time")
    })
    List<Dish> selectActiveByShopId(Long shopId);
    
    @Insert("INSERT INTO dish (shop_id, dish_name, dish_desc, price, original_price, dish_image, category, stock) " +
            "VALUES (#{shopId}, #{dishName}, #{dishDesc}, #{price}, #{originalPrice}, #{dishImage}, #{category}, #{stock})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Dish dish);
    
    @Update("UPDATE dish SET dish_name = #{dishName}, dish_desc = #{dishDesc}, price = #{price}, " +
            "original_price = #{originalPrice}, dish_image = #{dishImage}, category = #{category}, stock = #{stock}, status = #{status} " +
            "WHERE id = #{id}")
    int update(Dish dish);
    
    @Update("UPDATE dish SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
    
    @Delete("DELETE FROM dish WHERE id = #{id}")
    int deleteById(Long id);
    
    @Update("UPDATE dish SET stock = stock - #{quantity}, sales_count = sales_count + #{quantity} WHERE id = #{dishId} AND stock >= #{quantity}")
    int decreaseStock(@Param("dishId") Long dishId, @Param("quantity") Integer quantity);
    
    @Select("SELECT d.*, s.shop_name as shop_name FROM dish d LEFT JOIN shop s ON d.shop_id = s.id " +
            "WHERE d.status = 1 AND (d.dish_name LIKE CONCAT('%', #{keyword}, '%') OR d.dish_desc LIKE CONCAT('%', #{keyword}, '%'))")
    @Results({
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "dishName", column = "dish_name"),
        @Result(property = "dishDesc", column = "dish_desc"),
        @Result(property = "originalPrice", column = "original_price"),
        @Result(property = "dishImage", column = "dish_image"),
        @Result(property = "salesCount", column = "sales_count"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "updateTime", column = "update_time")
    })
    List<Dish> searchByName(String keyword);
}
