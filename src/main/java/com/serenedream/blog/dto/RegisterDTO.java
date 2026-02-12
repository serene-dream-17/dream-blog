package com.serenedream.blog.dto;

import lombok.Data;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 18:37
 * @Explanation: 前端向后端发送注册请求时需要携带的数据
 */
@Data
public class RegisterDTO {
    private String name;
    private String sex;
    private String username;
    private String password;
    private String email;
    private String introduction;
    private String birthday;
}
