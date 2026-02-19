package com.serenedream.blog.service.impl;

import com.serenedream.blog.mapper.RoleMapper;
import com.serenedream.blog.service.RoleService;
import com.serenedream.blog.vo.RoleVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/16 : 14:05
 * @Explanation:
 */
@Service
@Slf4j
public class RoleServiceImpl implements RoleService {
    @Autowired
    RoleMapper roleMapper;

    @Override
    public List<RoleVO> selectRoleByUserNo(String userNo) {
        List<RoleVO> vo = roleMapper.selectRoleByUserNo(userNo);
        return vo;
    }

    @Override
    public List<String> getRoleCodeByUserNo(String userNo) {
        return roleMapper.getRoleCodeByUserNo(userNo);
    }
}
