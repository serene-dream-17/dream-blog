package com.serenedream.blog.config;

import com.serenedream.blog.common.interceptor.UserInterceptor;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/14 : 10:42
 * @Explanation:
 */
@Configuration
public class UserMvcConfig implements WebMvcConfigurer {
    @Resource
    UserInterceptor userInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(userInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/test",
                        "/auth/register",
                        "/auth/send-code",
                        "/auth/login"
                );
    }
}