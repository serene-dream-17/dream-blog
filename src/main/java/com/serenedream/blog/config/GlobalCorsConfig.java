package com.serenedream.blog.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * 解决跨域错误
 */
@Configuration
public class GlobalCorsConfig {
    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();

        // 1. 允许哪些域名访问？
        // 开发环境可以使用 addAllowedOriginPattern("*")，
        // 生产环境建议指定具体域名如 "http://www.yourdomain.com"
        config.addAllowedOriginPattern("*");

        // 2. 是否允许携带 Cookie/Token
        config.setAllowCredentials(true);

        // 3. 允许哪些 HTTP 方法 (GET, POST, PUT, DELETE, OPTIONS等)
        config.addAllowedMethod("*");

        // 4. 允许哪些 Header 头信息
        config.addAllowedHeader("*");

        // 5. 预检请求（OPTIONS）的缓存时间，单位秒
        config.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // 对所有接口生效
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}