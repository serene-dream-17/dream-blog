package com.serenedream.blog.vo;

import lombok.Data;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/16 : 14:07
 * @Explanation: 向前端传输 User 相关的 Role 信息
 */
@Data
public class RoleVO {
    private String roleNo;
    private String roleName;
    private String roleCode;
}
