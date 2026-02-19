package com.serenedream.blog.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.serenedream.blog.dto.UpdatePasswordDTO;
import com.serenedream.blog.dto.UserUpdateProfileDTO;
import com.serenedream.blog.entity.User;
import com.serenedream.blog.mapper.UserMapper;
import com.serenedream.blog.service.UserService;
import com.serenedream.blog.vo.UserVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/15 : 15:20
 * @Explanation:
 */
@Service
@Slf4j
public class UserServiceImpl implements UserService {
    @Autowired
    UserMapper userMapper;

    @Override
    public UserVO getUserByUsername(String username) {
        User user = userMapper.selectByUsername(username);

        // 判空处理
        if (user == null) {
            return null;
        }

        // 一行代码代替所有的 get/set
        // 它会自动匹配字段名相同的属性进行赋值
        UserVO vo = BeanUtil.copyProperties(user, UserVO.class);

        return vo;
    }

    @Override
    public UserVO updateProfile(UserUpdateProfileDTO userDTO, String username) {
        if (userMapper.selectByUsername(username) == null) {
            return null;
        }

        User user = BeanUtil.copyProperties(userDTO, User.class);
        user.setUsername(username);

        int flag = userMapper.updateProfile(user);

        if (flag > 0) {
            return BeanUtil.copyProperties(userMapper.selectByUsername(username), UserVO.class);
        } else {
            return null;
        }
    }

    @Override
    public int updatePassword(UpdatePasswordDTO updatePasswordDTO, String username) {
        if (userMapper.selectByUsername(username) == null) {
            return 0;
        }

        return userMapper.updatePassword(username, updatePasswordDTO.getPassword());
    }
}
