package com.serenedream.blog.service.impl;

import com.serenedream.blog.mapper.RoleMapper;
import com.serenedream.blog.service.RoleService;
import com.serenedream.blog.vo.RoleVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/16 : 14:05
 * @Explanation:
 */
@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    RoleMapper roleMapper;

    @Override
    public List<RoleVo> selectRoleByUserNo(String userNo) {
        List<RoleVo> roleVo = roleMapper.selectRoleByUserNo(userNo);
        return roleVo;
    }
}
