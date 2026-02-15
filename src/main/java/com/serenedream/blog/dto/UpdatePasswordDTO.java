package com.serenedream.blog.dto;

import lombok.Data;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/15 : 16:18
 * @Explanation:
 */
@Data
public class UpdatePasswordDTO {
    private String token;
    private String password;
}
