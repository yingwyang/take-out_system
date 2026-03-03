package com.campus.takeout.mapper;

import com.campus.takeout.entity.Shop;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ShopMapper {
    
    @Select("SELECT * FROM shop WHERE id = #{id}")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopName", column = "shop_name"),
        @Result(property = "shopDesc", column = "shop_desc"),
        @Result(property = "shopAddress", column = "shop_address"),
        @Result(property = "shopPhone", column = "shop_phone"),
        @Result(property = "shopImage", column = "shop_image"),
        @Result(property = "businessHours", column = "business_hours"),
        @Result(property = "salesCount", column = "sales_count")
    })
    Shop selectById(Long id);
    
    @Select("SELECT * FROM shop WHERE user_id = #{userId}")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopName", column = "shop_name"),
        @Result(property = "shopDesc", column = "shop_desc"),
        @Result(property = "shopAddress", column = "shop_address"),
        @Result(property = "shopPhone", column = "shop_phone"),
        @Result(property = "shopImage", column = "shop_image"),
        @Result(property = "businessHours", column = "business_hours"),
        @Result(property = "salesCount", column = "sales_count")
    })
    Shop selectByUserId(Long userId);
    
    @Select("SELECT * FROM shop")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopName", column = "shop_name"),
        @Result(property = "shopDesc", column = "shop_desc"),
        @Result(property = "shopAddress", column = "shop_address"),
        @Result(property = "shopPhone", column = "shop_phone"),
        @Result(property = "shopImage", column = "shop_image"),
        @Result(property = "businessHours", column = "business_hours"),
        @Result(property = "salesCount", column = "sales_count")
    })
    List<Shop> selectAll();
    
    @Select("SELECT * FROM shop WHERE category = #{category}")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopName", column = "shop_name"),
        @Result(property = "shopDesc", column = "shop_desc"),
        @Result(property = "shopAddress", column = "shop_address"),
        @Result(property = "shopPhone", column = "shop_phone"),
        @Result(property = "shopImage", column = "shop_image"),
        @Result(property = "businessHours", column = "business_hours"),
        @Result(property = "salesCount", column = "sales_count")
    })
    List<Shop> selectByCategory(String category);
    
    @Insert("INSERT INTO shop (user_id, shop_name, shop_desc, shop_address, shop_phone, shop_image, business_hours, category) " +
            "VALUES (#{userId}, #{shopName}, #{shopDesc}, #{shopAddress}, #{shopPhone}, #{shopImage}, #{businessHours}, #{category})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Shop shop);
    
    @Update("UPDATE shop SET shop_name = #{shopName}, shop_desc = #{shopDesc}, shop_address = #{shopAddress}, " +
            "shop_phone = #{shopPhone}, shop_image = #{shopImage}, business_hours = #{businessHours}, category = #{category} " +
            "WHERE id = #{id}")
    int update(Shop shop);
    
    @Delete("DELETE FROM shop WHERE id = #{id}")
    int deleteById(Long id);
    
    @Select("SELECT * FROM shop WHERE shop_name LIKE CONCAT('%', #{keyword}, '%') OR shop_desc LIKE CONCAT('%', #{keyword}, '%')")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopName", column = "shop_name"),
        @Result(property = "shopDesc", column = "shop_desc"),
        @Result(property = "shopAddress", column = "shop_address"),
        @Result(property = "shopPhone", column = "shop_phone"),
        @Result(property = "shopImage", column = "shop_image"),
        @Result(property = "businessHours", column = "business_hours"),
        @Result(property = "salesCount", column = "sales_count")
    })
    List<Shop> searchByName(String keyword);

    @Select("SELECT * FROM shop WHERE status = 1 OR status IS NULL")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopName", column = "shop_name"),
        @Result(property = "shopDesc", column = "shop_desc"),
        @Result(property = "shopAddress", column = "shop_address"),
        @Result(property = "shopPhone", column = "shop_phone"),
        @Result(property = "shopImage", column = "shop_image"),
        @Result(property = "businessHours", column = "business_hours"),
        @Result(property = "salesCount", column = "sales_count")
    })
    List<Shop> selectActiveShops();

    @Update("UPDATE shop SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
}
