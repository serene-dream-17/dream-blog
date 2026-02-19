package com.serenedream.blog.common;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/19 : 10:52
 * @Explanation:
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e, HttpServletRequest request) {
        // 记录异常的详细信息，包括请求 URL 和堆栈
        log.error("系统运行异常! URL: {}, 原因: ", request.getRequestURL(), e);

        return Result.error(null, "服务器开小差了，请稍后再试");
    }
}