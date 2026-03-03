package com.campus.takeout.mapper;

import com.campus.takeout.entity.Order;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {
    
    @Select("SELECT * FROM `order` WHERE id = #{id}")
    @Results({
        @Result(property = "orderNo", column = "order_no"),
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "deliveryId", column = "delivery_id"),
        @Result(property = "totalAmount", column = "total_amount"),
        @Result(property = "deliveryFee", column = "delivery_fee"),
        @Result(property = "contactName", column = "contact_name"),
        @Result(property = "contactPhone", column = "contact_phone"),
        @Result(property = "payStatus", column = "pay_status"),
        @Result(property = "payTime", column = "pay_time"),
        @Result(property = "acceptTime", column = "accept_time"),
        @Result(property = "deliveryTime", column = "delivery_time"),
        @Result(property = "arriveTime", column = "arrive_time"),
        @Result(property = "completeTime", column = "complete_time"),
        @Result(property = "cancelTime", column = "cancel_time"),
        @Result(property = "cancelReason", column = "cancel_reason"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "updateTime", column = "update_time")
    })
    Order selectById(Long id);
    
    @Select("SELECT * FROM `order` WHERE order_no = #{orderNo}")
    @Results({
        @Result(property = "orderNo", column = "order_no"),
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "deliveryId", column = "delivery_id"),
        @Result(property = "totalAmount", column = "total_amount"),
        @Result(property = "deliveryFee", column = "delivery_fee"),
        @Result(property = "contactName", column = "contact_name"),
        @Result(property = "contactPhone", column = "contact_phone"),
        @Result(property = "payStatus", column = "pay_status"),
        @Result(property = "payTime", column = "pay_time"),
        @Result(property = "acceptTime", column = "accept_time"),
        @Result(property = "deliveryTime", column = "delivery_time"),
        @Result(property = "arriveTime", column = "arrive_time"),
        @Result(property = "completeTime", column = "complete_time"),
        @Result(property = "cancelTime", column = "cancel_time"),
        @Result(property = "cancelReason", column = "cancel_reason"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "updateTime", column = "update_time")
    })
    Order selectByOrderNo(String orderNo);
    
    @Select("SELECT * FROM `order` WHERE user_id = #{userId} ORDER BY create_time DESC")
    @Results({
        @Result(property = "orderNo", column = "order_no"),
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "deliveryId", column = "delivery_id"),
        @Result(property = "totalAmount", column = "total_amount"),
        @Result(property = "deliveryFee", column = "delivery_fee"),
        @Result(property = "contactName", column = "contact_name"),
        @Result(property = "contactPhone", column = "contact_phone"),
        @Result(property = "payStatus", column = "pay_status"),
        @Result(property = "payTime", column = "pay_time"),
        @Result(property = "acceptTime", column = "accept_time"),
        @Result(property = "deliveryTime", column = "delivery_time"),
        @Result(property = "arriveTime", column = "arrive_time"),
        @Result(property = "completeTime", column = "complete_time"),
        @Result(property = "cancelTime", column = "cancel_time"),
        @Result(property = "cancelReason", column = "cancel_reason"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "updateTime", column = "update_time")
    })
    List<Order> selectByUserId(Long userId);
    
    @Select("SELECT * FROM `order` WHERE shop_id = #{shopId} ORDER BY create_time DESC")
    @Results({
        @Result(property = "orderNo", column = "order_no"),
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "deliveryId", column = "delivery_id"),
        @Result(property = "totalAmount", column = "total_amount"),
        @Result(property = "deliveryFee", column = "delivery_fee"),
        @Result(property = "contactName", column = "contact_name"),
        @Result(property = "contactPhone", column = "contact_phone"),
        @Result(property = "payStatus", column = "pay_status"),
        @Result(property = "payTime", column = "pay_time"),
        @Result(property = "acceptTime", column = "accept_time"),
        @Result(property = "deliveryTime", column = "delivery_time"),
        @Result(property = "arriveTime", column = "arrive_time"),
        @Result(property = "completeTime", column = "complete_time"),
        @Result(property = "cancelTime", column = "cancel_time"),
        @Result(property = "cancelReason", column = "cancel_reason"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "updateTime", column = "update_time")
    })
    List<Order> selectByShopId(Long shopId);
    
    @Select("SELECT * FROM `order` WHERE delivery_id = #{deliveryId} ORDER BY create_time DESC")
    @Results({
        @Result(property = "orderNo", column = "order_no"),
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "deliveryId", column = "delivery_id"),
        @Result(property = "totalAmount", column = "total_amount"),
        @Result(property = "deliveryFee", column = "delivery_fee"),
        @Result(property = "contactName", column = "contact_name"),
        @Result(property = "contactPhone", column = "contact_phone"),
        @Result(property = "payStatus", column = "pay_status"),
        @Result(property = "payTime", column = "pay_time"),
        @Result(property = "acceptTime", column = "accept_time"),
        @Result(property = "deliveryTime", column = "delivery_time"),
        @Result(property = "arriveTime", column = "arrive_time"),
        @Result(property = "completeTime", column = "complete_time"),
        @Result(property = "cancelTime", column = "cancel_time"),
        @Result(property = "cancelReason", column = "cancel_reason"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "updateTime", column = "update_time")
    })
    List<Order> selectByDeliveryId(Long deliveryId);
    
    @Insert("INSERT INTO `order` (order_no, user_id, shop_id, total_amount, delivery_fee, remark, address, contact_name, contact_phone, status, pay_status) " +
            "VALUES (#{orderNo}, #{userId}, #{shopId}, #{totalAmount}, #{deliveryFee}, #{remark}, #{address}, #{contactName}, #{contactPhone}, #{status}, #{payStatus})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Order order);
    
    @Update("UPDATE `order` SET status = #{status}, delivery_id = #{deliveryId} WHERE id = #{id}")
    int updateStatusAndDelivery(Order order);
    
    @Update("UPDATE `order` SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
    
    @Update("UPDATE `order` SET status = #{status}, complete_time = NOW() WHERE id = #{id}")
    int updateStatusAndCompleteTime(@Param("id") Long id, @Param("status") Integer status);

    @Update("UPDATE `order` SET status = #{status}, arrive_time = NOW() WHERE id = #{id}")
    int updateStatusAndArriveTime(@Param("id") Long id, @Param("status") Integer status);
    
    @Select("SELECT * FROM `order` WHERE status = 2 ORDER BY create_time DESC")
    @Results({
        @Result(property = "orderNo", column = "order_no"),
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "deliveryId", column = "delivery_id"),
        @Result(property = "totalAmount", column = "total_amount"),
        @Result(property = "deliveryFee", column = "delivery_fee"),
        @Result(property = "contactName", column = "contact_name"),
        @Result(property = "contactPhone", column = "contact_phone"),
        @Result(property = "payStatus", column = "pay_status"),
        @Result(property = "payTime", column = "pay_time"),
        @Result(property = "acceptTime", column = "accept_time"),
        @Result(property = "deliveryTime", column = "delivery_time"),
        @Result(property = "arriveTime", column = "arrive_time"),
        @Result(property = "completeTime", column = "complete_time"),
        @Result(property = "cancelTime", column = "cancel_time"),
        @Result(property = "cancelReason", column = "cancel_reason"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "updateTime", column = "update_time")
    })
    List<Order> selectPendingOrders();

    @Select("SELECT * FROM `order` ORDER BY create_time DESC")
    @Results({
        @Result(property = "orderNo", column = "order_no"),
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "deliveryId", column = "delivery_id"),
        @Result(property = "totalAmount", column = "total_amount"),
        @Result(property = "deliveryFee", column = "delivery_fee"),
        @Result(property = "contactName", column = "contact_name"),
        @Result(property = "contactPhone", column = "contact_phone"),
        @Result(property = "payStatus", column = "pay_status"),
        @Result(property = "payTime", column = "pay_time"),
        @Result(property = "acceptTime", column = "accept_time"),
        @Result(property = "deliveryTime", column = "delivery_time"),
        @Result(property = "arriveTime", column = "arrive_time"),
        @Result(property = "completeTime", column = "complete_time"),
        @Result(property = "cancelTime", column = "cancel_time"),
        @Result(property = "cancelReason", column = "cancel_reason"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "updateTime", column = "update_time")
    })
    List<Order> selectAllOrders();
}
