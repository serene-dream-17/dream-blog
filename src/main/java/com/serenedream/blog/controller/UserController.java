package com.serenedream.blog.controller;

import com.serenedream.blog.common.Result;
import com.serenedream.blog.service.UserService;
import com.serenedream.blog.util.JwtUtil;
import com.serenedream.blog.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 22:33
 * @Explanation: 在登陆后对用户的信息进行查找、修改、删除
 */
@RequestMapping("user")
@RestController
public class UserController {
    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    UserService userService;

    @GetMapping("getCurrentUser")
    public Result<UserVO> getCurrentUser(String token) {
        boolean validate = jwtUtil.validate(token);
        if (validate) {
            String usernameByToken = jwtUtil.getUsernameByToken(token);
            UserVO vo = userService.getUserByUsername(usernameByToken);
            return Result.success(vo, "token 校验通过");
        } else {
            return Result.error(null, "token 校验未通过");
        }
    }
}
