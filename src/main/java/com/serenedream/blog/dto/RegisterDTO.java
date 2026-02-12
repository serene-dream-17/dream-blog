package com.serenedream.blog.dto;

import lombok.Data;

import java.time.LocalDate;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 18:37
 * @Explanation: 前端向后端发送注册请求时需要携带的数据
 */
@Data
public class RegisterDTO {
    private String name;
    // 性别 (M:男, F:女, U:未知)
    private String sex;
    // 用户登录账号
    private String username;
    // 用户邮箱
    private String email;
    // 加密后的密码
    private String password;
    // 用户简介
    private String introduction;
    // 用户生日
    private LocalDate birthday;
    // 用户头像URL
    private String avatarUrl;
}
