package com.serenedream.blog.service.impl;

import com.serenedream.blog.dto.LoginDTO;
import com.serenedream.blog.dto.RegisterDTO;
import com.serenedream.blog.service.AuthService;
import com.serenedream.blog.vo.LoginVO;
import com.serenedream.blog.vo.RegisterVO;
import org.springframework.stereotype.Service;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 22:46
 * @Explanation: 提供用户登录、注册的服务
 */
@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public LoginVO login(LoginDTO login) {
        return null;
    }

    @Override
    public RegisterVO register(RegisterDTO register) {
        return null;
    }
}
