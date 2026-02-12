package com.serenedream.blog.service;

import com.serenedream.blog.dto.LoginDTO;
import com.serenedream.blog.dto.RegisterDTO;
import com.serenedream.blog.vo.LoginVO;
import com.serenedream.blog.vo.RegisterVO;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 22:45
 * @Explanation: 提供用户登录、注册服务的标准
 */
public interface AuthService {
    /**
     * 用户登录
     * @param login 登录参数（用户名/密码）
     * @return 登录成功后的用户信息和令牌
     */
    LoginVO login(LoginDTO login);

    /**
     * 用户注册
     * @param register 注册参数
     * @return 注册成功的用户信息
     */
    RegisterVO register(RegisterDTO register);
}
