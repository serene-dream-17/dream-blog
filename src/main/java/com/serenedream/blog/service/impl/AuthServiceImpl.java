package com.serenedream.blog.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.IdUtil;
import com.serenedream.blog.dto.LoginDTO;
import com.serenedream.blog.dto.RegisterDTO;
import com.serenedream.blog.entity.User;
import com.serenedream.blog.mapper.UserMapper;
import com.serenedream.blog.service.AuthService;
import com.serenedream.blog.vo.LoginVO;
import com.serenedream.blog.vo.RegisterVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 22:46
 * @Explanation: 提供用户登录、注册的服务
 */
@Service
@Slf4j
public class AuthServiceImpl implements AuthService {
    @Autowired
    UserMapper userMapper;

    @Override
    public LoginVO login(LoginDTO login) {
        User user = userMapper.selectByUsername(login.getUsername());
        LoginVO vo = BeanUtil.copyProperties(user, LoginVO.class);
        return vo;
    }

    @Override
    public RegisterVO register(RegisterDTO register) {
        User user = BeanUtil.copyProperties(register, User.class);
        user.setUserNo(IdUtil.fastSimpleUUID());

        int insert = userMapper.insert(user);

        RegisterVO vo = BeanUtil.copyProperties(register, RegisterVO.class);
        if (insert > 0) {
            vo.setUsername(register.getUsername());
            return vo;
        }

        return vo;
    }
}
