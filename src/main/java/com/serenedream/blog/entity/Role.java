package com.serenedream.blog.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/13 : 10:00
 * @Explanation: 角色
 */
@Data
public class Role {
    private Long id;
    private String roleNo;
    private String roleName;
    private String roleCode;
    private Integer status;
    private Integer isDeleted;
    private LocalDateTime gmtCreate;
    private LocalDateTime gmtModified;
}
