package com.serenedream.blog.common.interceptor;

import cn.hutool.core.util.StrUtil;
import com.serenedream.blog.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/14 : 11:58
 * @Explanation:
 */
@Component
public class UserInterceptor implements HandlerInterceptor {

    @Autowired
    JwtUtil jwtUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1. 放行 OPTIONS 请求
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        // 2. 获取 Header 中的 Authorization
        String authHeader = request.getHeader("Authorization");
        String token = null;

        if (StrUtil.isNotBlank(authHeader) && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        }

        // 3. 核心逻辑修改：验证 Token
        // 如果 token 不为空且验证通过，直接放行
        if (StrUtil.isNotBlank(token) && jwtUtil.validate(token)) {
            return true;
        }

        // 4. 只有验证失败才走到这里：返回 401
        response.setStatus(401);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"code\":401,\"message\":\"登录已过期或未登录\"}");

        // 拦截请求
        return false;
    }
}
