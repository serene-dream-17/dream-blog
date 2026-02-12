package com.serenedream.blog.controller;

import com.serenedream.blog.dto.LoginDTO;
import com.serenedream.blog.dto.RegisterDTO;
import org.springframework.web.bind.annotation.*;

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
     *
     * @param loginDTO 前端向后端发送登录请求时需要携带的数据
     * @return 访问页面返回 login 表明当前使用的是登录接口
     */
    @PostMapping("login")
    public String login(@RequestBody LoginDTO loginDTO) {
        String res = loginDTO.getUsername() + loginDTO.getPassword();
        return res;
    }

    /**
     * 用户注册
     *
     * @param registerDTO 前端向后端发送注册请求时需要携带的数据
     * @return 访问页面返回 register 表明当前使用的是注册接口
     */
    @PostMapping("register")
    public String register(@RequestBody RegisterDTO registerDTO) {
        System.out.println(registerDTO);
        return "register";
    }
}
