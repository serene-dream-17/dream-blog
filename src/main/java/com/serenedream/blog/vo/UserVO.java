package com.serenedream.blog.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 20:07
 * @Explanation: 经过校验后，向前端发送用户相关的信息
 */
@Data
public class UserVO {
    // 用户唯一编号(对外展示和查询使用)
    private String userNo;
    // 用户昵称
    private String name;
    // 性别 (M:男, F:女, U:未知)
    private String sex;
    // 用户登录账号
    private String username;
    // 用户邮箱
    private String email;
    // 用户简介
    private String introduction;
    // 用户生日
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthday;
    // 用户头像URL
    private String avatarUrl;
    // 账户状态 (0:禁用, 1:启用, 2:锁定)
    private Integer status;
    // 注册时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime gmtCreate;
    // 最后登录时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime lastLoginTime;
}