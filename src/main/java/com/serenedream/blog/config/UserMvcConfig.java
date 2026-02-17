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
                // 拦截所有路径
                .addPathPatterns("/**")
                .excludePathPatterns(
                        // 1. 认证相关
                        "/auth/login",
                        "/auth/register",
                        "/auth/send-code",

                        // 2. 文章阅读相关（游客可见）
                        // 注意：这里用 ** 匹配所有ID
                        "/article/list",
                        "/article/search",
                        "/article/search-category",
                        "/article/detail/**",

                        "/category/**",

                        // 3. 静态资源与文件
                        // 放行上传的头像和文章图片
                        "/files/**",
                        // 放行 SpringBoot 内部错误页面（防止报错时拦截器二次拦截导致信息丢失）
                        "/error",
                        // 测试接口
                        "/test"
                );
    }
}