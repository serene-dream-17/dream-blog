package com.serenedream.blog.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/15 : 15:36
 * @Explanation: 用户修改个人资料传输对象
 */
@Data
public class UserUpdateProfileDTO {
    private String userNo;
    private String name;
    private String sex;
    private String introduction;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthday;
    private String avatarUrl;
    private String token;
}