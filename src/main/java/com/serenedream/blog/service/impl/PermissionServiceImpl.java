package com.serenedream.blog.service.impl;

import com.serenedream.blog.mapper.PermissionMapper;
import com.serenedream.blog.service.PermissionService;
import com.serenedream.blog.vo.PermissionVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/16 : 17:25
 * @Explanation:
 */
@Service
@Slf4j
public class PermissionServiceImpl implements PermissionService {
    @Autowired
    PermissionMapper permissionMapper;

    @Override
    public List<PermissionVO> getPermissionByUserNo(String userNo) {
        return permissionMapper.getPermissionByUserNo(userNo);
    }
}
