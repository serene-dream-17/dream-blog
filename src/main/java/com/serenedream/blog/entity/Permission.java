package com.serenedream.blog.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/13 : 10:00
 * @Explanation:
 */
@Data
public class Permission {
    private Long id;
    private String permissionNo;
    private String permissionName;
    private String permissionCode;
    private String resourceType;
    private String resourcePath;
    private String requestMethod;
    private Long parentId;
    private Integer sortOrder;
    private Integer status;
    private Integer isDeleted;
    private LocalDateTime gmtCreate;
    private LocalDateTime gmtModified;
}