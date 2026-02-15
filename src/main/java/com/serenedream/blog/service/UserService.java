package com.serenedream.blog.service;

import com.serenedream.blog.dto.UpdatePasswordDTO;
import com.serenedream.blog.dto.UserUpdateProfileDTO;
import com.serenedream.blog.vo.UserVO;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/15 : 15:20
 * @Explanation:
 */
public interface UserService {

    UserVO getUserByUsername(String username);

    UserVO updateProfile(UserUpdateProfileDTO userDTO, String username);

    int updatePassword(UpdatePasswordDTO updatePasswordDTO, String usernameByToken);
}
