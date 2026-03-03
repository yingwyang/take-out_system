package com.campus.takeout.mapper;

import com.campus.takeout.entity.Message;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface MessageMapper {
    
    @Select("SELECT * FROM message WHERE id = #{id}")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "replyTime", column = "reply_time"),
        @Result(property = "createTime", column = "create_time")
    })
    Message selectById(Long id);
    
    @Select("SELECT * FROM message WHERE user_id = #{userId} ORDER BY create_time DESC")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "replyTime", column = "reply_time"),
        @Result(property = "createTime", column = "create_time")
    })
    List<Message> selectByUserId(Long userId);
    
    @Select("SELECT * FROM message WHERE shop_id = #{shopId} ORDER BY create_time DESC")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "replyTime", column = "reply_time"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "user", column = "user_id", one = @One(select = "com.campus.takeout.mapper.UserMapper.selectById"))
    })
    List<Message> selectByShopId(Long shopId);
    
    @Select("SELECT * FROM message ORDER BY create_time DESC")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "replyTime", column = "reply_time"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "user", column = "user_id", one = @One(select = "com.campus.takeout.mapper.UserMapper.selectById"))
    })
    List<Message> selectAll();
    
    @Select("SELECT * FROM message WHERE status = 0 ORDER BY create_time DESC")
    @Results({
        @Result(property = "userId", column = "user_id"),
        @Result(property = "shopId", column = "shop_id"),
        @Result(property = "replyTime", column = "reply_time"),
        @Result(property = "createTime", column = "create_time")
    })
    List<Message> selectUnreplied();
    
    @Insert("INSERT INTO message (user_id, shop_id, title, content) VALUES (#{userId}, #{shopId}, #{title}, #{content})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Message message);
    
    @Update("UPDATE message SET reply = #{reply}, reply_time = NOW(), status = 1 WHERE id = #{id}")
    int updateReply(@Param("id") Long id, @Param("reply") String reply);
    
    @Delete("DELETE FROM message WHERE id = #{id}")
    int deleteById(Long id);
    
    @Delete("DELETE FROM message WHERE user_id = #{userId}")
    int deleteByUserId(Long userId);
}
