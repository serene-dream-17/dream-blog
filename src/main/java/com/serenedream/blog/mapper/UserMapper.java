package com.serenedream.blog.mapper;

import com.serenedream.blog.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 23:05
 * @Explanation:
 */
@Mapper
public interface UserMapper {
    List<User> selectAll();
    /**
     * 根据用户名查询用户（登录用）
     *
     * @param username 用户名
     * @return 用户实体
     */
    User selectByUsername(@Param("username") String username);

    int insert(@Param("user") User user);

    int updateProfile(@Param("user") User user);

    int updatePassword(@Param("username") String username, @Param("password") String password);
}
