package com.serenedream.blog.controller;

import com.serenedream.blog.common.Result;
import com.serenedream.blog.dto.UpdatePasswordDTO;
import com.serenedream.blog.dto.UserUpdateProfileDTO;
import com.serenedream.blog.service.UserService;
import com.serenedream.blog.util.JwtUtil;
import com.serenedream.blog.vo.UserVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 22:33
 * @Explanation: 在登陆后对用户的信息进行查找、修改、删除
 */
@RequestMapping("user")
@RestController
@Slf4j
public class UserController {
    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    UserService userService;

    @GetMapping("getCurrentUser")
    public Result<UserVO> getCurrentUser(@RequestParam("token") String token) {
        boolean validate = jwtUtil.validate(token);
        if (validate) {
            String usernameByToken = jwtUtil.getUsernameByToken(token);
            UserVO vo = userService.getUserByUsername(usernameByToken);
            return Result.success(vo, "token 校验通过");
        } else {
            return Result.error(null, "token 校验未通过");
        }
    }

    @PostMapping("updateProfile")
    public Result<UserVO> updateProfile(@RequestBody UserUpdateProfileDTO userDTO) {
        boolean validate = jwtUtil.validate(userDTO.getToken());
        if (validate) {
            UserVO vo = userService.updateProfile(userDTO, jwtUtil.getUsernameByToken(userDTO.getToken()));
            return Result.success(vo, "用户信息更新成功");
        } else {
            return Result.error(null, "token 校验未通过");
        }
    }

    @PostMapping("updatePassword")
    public Result<Integer> updatePassword(@RequestBody UpdatePasswordDTO updatePasswordDTO) {
        boolean validate = jwtUtil.validate(updatePasswordDTO.getToken());
        if (validate) {
            int vo = userService.updatePassword(updatePasswordDTO, jwtUtil.getUsernameByToken(updatePasswordDTO.getToken()));
            return Result.success(vo, "密码更改成功");
        } else {
            return Result.error(null, "token 校验未通过");
        }
    }

}
