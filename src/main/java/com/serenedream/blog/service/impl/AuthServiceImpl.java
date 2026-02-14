package com.serenedream.blog.service.impl;

import cn.hutool.core.util.IdUtil;
import com.serenedream.blog.dto.LoginDTO;
import com.serenedream.blog.dto.RegisterDTO;
import com.serenedream.blog.entity.User;
import com.serenedream.blog.mapper.UserMapper;
import com.serenedream.blog.service.AuthService;
import com.serenedream.blog.vo.LoginVO;
import com.serenedream.blog.vo.RegisterVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 22:46
 * @Explanation: 提供用户登录、注册的服务
 */
@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    UserMapper userMapper;

    @Override
    public LoginVO login(LoginDTO login) {
        User user = userMapper.selectByUsername(login.getUsername());
        LoginVO vo = new LoginVO();
        vo.setUserNo(user.getUserNo());
        vo.setName(user.getName());
        vo.setUsername(user.getUsername());
        vo.setEmail(user.getEmail());
        vo.setAvatarUrl(user.getAvatarUrl());
        return vo;
    }

    @Override
    public RegisterVO register(RegisterDTO register) {
        User user = new User();
        user.setUserNo(IdUtil.objectId() + IdUtil.fastSimpleUUID().substring(0, 8));
        user.setName(register.getName());
        user.setSex(register.getSex());
        user.setUsername(register.getUsername());
        user.setEmail(register.getEmail());
        user.setPassword(register.getPassword());
        user.setIntroduction(register.getIntroduction());
        user.setAvatarUrl(register.getAvatarUrl());
        user.setBirthday(register.getBirthday());

        int insert = userMapper.insert(user);

        RegisterVO vo = new RegisterVO();
        if (insert > 0) {
            vo.setUsername(register.getUsername());
            return vo;
        }

        return vo;
    }
}
