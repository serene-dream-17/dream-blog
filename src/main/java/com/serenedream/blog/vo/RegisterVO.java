package com.serenedream.blog.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 20:07
 * @Explanation: 向前端返回注册后的数据
 */
@Data
public class RegisterVO {
    // 用户唯一编号（对外暴露）
    private String userNo;

    // 用户名
    private String username;

    // 用户昵称
    private String name;

    // 用户邮箱
    private String email;

    // 头像URL
    private String avatarUrl;

    // 注册成功提示
    private String message;

    // 是否自动登录（通常注册成功直接登录）
    private Boolean autoLogin;

    // 登录令牌（如果自动登录）
    private String token;

    // 令牌类型
    private String tokenType;

    // 注册时间
    private LocalDateTime registerTime;
}
