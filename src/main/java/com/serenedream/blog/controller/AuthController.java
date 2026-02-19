package com.serenedream.blog.controller;

import com.serenedream.blog.common.Result;
import com.serenedream.blog.dto.LoginDTO;
import com.serenedream.blog.dto.RegisterDTO;
import com.serenedream.blog.service.AuthService;
import com.serenedream.blog.service.PermissionService;
import com.serenedream.blog.service.RoleService;
import com.serenedream.blog.util.JwtUtil;
import com.serenedream.blog.vo.LoginVO;
import com.serenedream.blog.vo.RegisterVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 18:13
 * @Explanation:
 */
@RequestMapping("auth")
@RestController
@Slf4j
public class AuthController {
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    AuthService authService;

    @Autowired
    RoleService roleService;

    @Autowired
    PermissionService permissionService;

    /**
     * 用户登录
     *
     * @param loginDTO 前端向后端发送登录请求时需要携带的数据
     * @return 访问页面返回 login 表明当前使用的是登录接口
     */
    @PostMapping("login")
    public Result<LoginVO> login(@RequestBody LoginDTO loginDTO) {
        LoginVO vo = authService.login(loginDTO);

        if (vo == null) {
            return Result.error(null, "用户不存在");
        }

        String token = jwtUtil.generateToken(
                vo.getUserNo(),
                vo.getUsername(),
                roleService.getRoleCodeByUserNo(vo.getUserNo()),
                permissionService.getPermissionByUserNo(vo.getUserNo())
        );
        vo.setToken(token);
        return Result.success(vo, "登录成功");
    }

    /**
     * 用户注册
     *
     * @param registerDTO 前端向后端发送注册请求时需要携带的数据
     * @return 访问页面返回 register 表明当前使用的是注册接口
     */
    @PostMapping("register")
    public Result<RegisterVO> register(@RequestBody RegisterDTO registerDTO) {
        RegisterVO register = authService.register(registerDTO);
        if (register == null) {
            return Result.error(null, "注册信息中存在错误");
        }

        String token = jwtUtil.generateToken(
                register.getUserNo(),
                register.getUsername(),
                roleService.getRoleCodeByUserNo(register.getUserNo()),
                permissionService.getPermissionByUserNo(register.getUserNo())
        );
        register.setToken(token);
        return Result.success(register, "注册成功");
    }

    /**
     * 退出登录
     *
     * @return
     */
    @PostMapping("logout")
    public Result<Void> logout() {
        // 如果有 Redis，可以在这里将当前 Token 加入黑名单
        // 如果是纯 JWT，前端直接丢弃 Token 即可，后端返回成功
        return Result.success(null, "退出成功");
    }

    @GetMapping("refreshToken")
    public Result<String> refreshToken(@RequestParam("token") String to) {
        String token = jwtUtil.refreshToken(to);
        return Result.success(token, "令牌刷新成功");
    }
}
