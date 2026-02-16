package com.serenedream.blog.vo;

import lombok.Data;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/16 : 17:28
 * @Explanation: 向前端传输 permission
 */
@Data
public class PermissionVO {
    private String permissionNo;
    private String permissionName;
    private String permissionCode;
    private String resourceType;
    private String resourcePath;
    private String requestMethod;
}
