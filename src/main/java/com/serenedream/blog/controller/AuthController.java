package com.serenedream.blog.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 18:13
 * @Explanation:
 */
@RequestMapping("auth")
@RestController
public class AuthController {
    /**
     * 用户登录
     * @param 暂无
     * @return 访问页面返回 login 表明当前使用的是登录接口
     */
    @GetMapping("login")
    public String login(){
        return "login";
    }

    /**
     * 用户注册
     * @param 暂无
     * @return 访问页面返回 register 表明当前使用的是注册接口
     */
    @PostMapping("register")
    public String register(){
        return "register";
    }
}
