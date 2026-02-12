package com.serenedream.blog.entity;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 22:38
 * @Explanation: 用户对象
 */
@Data
public class User {
    // 1. 核心标识
    // 主键ID
    private Long id;
    // 用户唯一编号(对外)
    private String userNo;

    // 2. 基本信息
    // 用户昵称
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

    // 3. 状态与审计
    // 账户状态 (0:禁用, 1:启用, 2:锁定)
    private Integer status;
    // 逻辑删除标识 (0:正常, 1:已删除)
    private Integer isDeleted;
    // 创建时间
    private LocalDateTime gmtCreate;
    // 最后修改时间
    private LocalDateTime gmtModified;
    // 最后登录时间
    private LocalDateTime lastLoginTime;
}
