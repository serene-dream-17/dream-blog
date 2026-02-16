package com.serenedream.blog.service;

import com.serenedream.blog.vo.RoleVO;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/16 : 14:05
 * @Explanation: 角色相关的服务接口
 */
public interface RoleService {
    List<RoleVO> selectRoleByUserNo(String userNo);

    List<String> getRoleCodeByUserNo(String userNo);
}
