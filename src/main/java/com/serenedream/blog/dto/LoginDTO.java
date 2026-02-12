package com.serenedream.blog.dto;

import lombok.Data;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 18:37
 * @Explanation: 前端向后端发送登录请求时需要携带的数据
 */
@Data
public class LoginDTO {
    private String username;
    private String password;
}
