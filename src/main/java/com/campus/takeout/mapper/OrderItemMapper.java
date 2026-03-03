package com.campus.takeout.mapper;

import com.campus.takeout.entity.OrderItem;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderItemMapper {
    
    @Select("SELECT * FROM order_item WHERE id = #{id}")
    @Results({
        @Result(property = "orderId", column = "order_id"),
        @Result(property = "dishId", column = "dish_id"),
        @Result(property = "dishName", column = "dish_name"),
        @Result(property = "dishImage", column = "dish_image")
    })
    OrderItem selectById(Long id);
    
    @Select("SELECT * FROM order_item WHERE order_id = #{orderId}")
    @Results({
        @Result(property = "orderId", column = "order_id"),
        @Result(property = "dishId", column = "dish_id"),
        @Result(property = "dishName", column = "dish_name"),
        @Result(property = "dishImage", column = "dish_image")
    })
    List<OrderItem> selectByOrderId(Long orderId);
    
    @Insert("INSERT INTO order_item (order_id, dish_id, dish_name, dish_image, price, quantity, subtotal) " +
            "VALUES (#{orderId}, #{dishId}, #{dishName}, #{dishImage}, #{price}, #{quantity}, #{subtotal})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(OrderItem orderItem);
    
    @Insert("<script>" +
            "INSERT INTO order_item (order_id, dish_id, dish_name, dish_image, price, quantity, subtotal) VALUES " +
            "<foreach collection='list' item='item' separator=','>" +
            "(#{item.orderId}, #{item.dishId}, #{item.dishName}, #{item.dishImage}, #{item.price}, #{item.quantity}, #{item.subtotal})" +
            "</foreach>" +
            "</script>")
    int batchInsert(@Param("list") List<OrderItem> orderItems);
}
