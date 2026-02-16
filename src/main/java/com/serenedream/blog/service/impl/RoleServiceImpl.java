package com.serenedream.blog.service.impl;

import com.serenedream.blog.mapper.RoleMapper;
import com.serenedream.blog.service.RoleService;
import com.serenedream.blog.vo.RoleVO;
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
    public List<RoleVO> selectRoleByUserNo(String userNo) {
        List<RoleVO> vo = roleMapper.selectRoleByUserNo(userNo);
        return vo;
    }

    @Override
    public String getRoleCodeByUserNo(String userNo) {
        List<String> roleCodes = roleMapper.getRoleCodeByUserNo(userNo);
        StringBuilder res = new StringBuilder();
        for (String roleCode : roleCodes) {
            res.append(',').append(roleCode);
        }
        return res.toString();
    }
}
