package com.serenedream.blog.service;

import com.serenedream.blog.vo.PermissionVO;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/16 : 17:24
 * @Explanation: 对于 Permission 的服务接口/类
 */
public interface PermissionService {
    List<PermissionVO> getPermissionByUserNo(String userNo);
}
