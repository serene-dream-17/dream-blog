/*
package com.serenedream.blog.filter;

import com.serenedream.blog.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

*/
/**
 * @author: Serene Dream
 * @DateTime: 2026/2/14 : 10:40
 * @Explanation:
 *//*

@Component
public class JwtRequestFilter implements GlobalFilter, Ordered {
    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getURI().getPath();
        if (path.endsWith("/auth/login")
                || path.endsWith("/auth/register")
                || path.contains("/article/list")
                || path.contains("/test")) {
            return chain.filter(exchange);
        }

        // 检查 http 请求头中是否带有 Authorization: Bearer token
        String authHeader = exchange.getRequest().getHeaders().getFirst("Authorization");
        String token = null;
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            // 解析 "Bearer " 后面的 token
            token = authHeader.substring(7);
        }

        // 判断 token 是否为空
        if (token == null || token.isEmpty()) {

            // 直接返回 401 不再往后走了
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        // 验证 token 是否有效

        boolean isValidated = false;
        try {
            isValidated = jwtUtil.validate(token);
        } catch (Exception e) {

        }

        if (!isValidated) {

            // 直接返回 401 不再往后走了
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        return chain.filter(exchange);
    }

    @Override
    public int getOrder() {
        return 0;
    }
}
*/
