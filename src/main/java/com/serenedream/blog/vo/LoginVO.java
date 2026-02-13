package com.serenedream.blog.vo;

import lombok.Data;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 20:06
 * @Explanation: 向前端返回登录后的后端数据
 */
@Data
public class LoginVO {
    // 用户编号
    private String userNo;
    // 用户名
    private String username;
    // 昵称
    private String name;
    // 邮箱
    private String email;
    // 头像
    private String avatarUrl;
    // JWT令牌
    private String token;
    // Bearer
    private String tokenType;
    // 过期时间(秒)
    private Long expiresIn;

    // ✅ 新增权限字段
    // 角色代码列表 ["ROLE_USER", "ROLE_ADMIN"]
    private List<String> roles;
    // 权限代码列表 ["article:list", "article:create"]
    private List<String> permissions;
}
