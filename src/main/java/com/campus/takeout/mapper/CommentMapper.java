package com.campus.takeout.mapper;

import com.campus.takeout.entity.Comment;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CommentMapper {
    
    @Select("SELECT * FROM comment WHERE id = #{id}")
    @Results({
        @Result(property = "orderId", column = "order_id"),
        @Result(property = "userId", column = "user_id"),
        @Result(property = "targetId", column = "target_id"),
        @Result(property = "targetType", column = "target_type"),
        @Result(property = "isAnonymous", column = "is_anonymous"),
        @Result(property = "replyTime", column = "reply_time"),
        @Result(property = "createTime", column = "create_time")
    })
    Comment selectById(Long id);
    
    @Select("SELECT * FROM comment WHERE order_id = #{orderId}")
    @Results({
        @Result(property = "orderId", column = "order_id"),
        @Result(property = "userId", column = "user_id"),
        @Result(property = "targetId", column = "target_id"),
        @Result(property = "targetType", column = "target_type"),
        @Result(property = "isAnonymous", column = "is_anonymous"),
        @Result(property = "replyTime", column = "reply_time"),
        @Result(property = "createTime", column = "create_time")
    })
    List<Comment> selectByOrderId(Long orderId);
    
    @Select("SELECT * FROM comment WHERE target_id = #{targetId} AND target_type = #{targetType} ORDER BY create_time DESC")
    @Results({
        @Result(property = "orderId", column = "order_id"),
        @Result(property = "userId", column = "user_id"),
        @Result(property = "targetId", column = "target_id"),
        @Result(property = "targetType", column = "target_type"),
        @Result(property = "isAnonymous", column = "is_anonymous"),
        @Result(property = "replyTime", column = "reply_time"),
        @Result(property = "createTime", column = "create_time"),
        @Result(property = "user", column = "user_id", one = @One(select = "com.campus.takeout.mapper.UserMapper.selectById"))
    })
    List<Comment> selectByTarget(@Param("targetId") Long targetId, @Param("targetType") Integer targetType);
    
    @Insert("INSERT INTO comment (order_id, user_id, target_id, target_type, rating, content, is_anonymous) " +
            "VALUES (#{orderId}, #{userId}, #{targetId}, #{targetType}, #{rating}, #{content}, #{isAnonymous})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Comment comment);
    
    @Update("UPDATE comment SET reply = #{reply}, reply_time = NOW() WHERE id = #{id}")
    int updateReply(@Param("id") Long id, @Param("reply") String reply);
    
    @Delete("DELETE FROM comment WHERE user_id = #{userId}")
    int deleteByUserId(Long userId);
    
    @Select("SELECT COUNT(*) FROM comment WHERE order_id = #{orderId}")
    int countByOrderId(Long orderId);
}
