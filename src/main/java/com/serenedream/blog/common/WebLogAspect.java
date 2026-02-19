package com.serenedream.blog.common;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import jakarta.servlet.http.HttpServletRequest;
import java.util.Arrays;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/19 : 10:50
 * @Explanation:
 */
@Aspect
@Component
@Slf4j
public class WebLogAspect {

    // 定义切点：监控所有 controller 包下的方法
    @Pointcut("execution(* com.serenedream.blog.controller..*.*(..))")
    public void webLog() {}

    @Around("webLog()")
    public Object doAround(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        // 开始请求：获取当前请求详情
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = attributes.getRequest();

        // 记录请求内容
        log.info("============== Start Request ==============");
        log.info("URL    : {}", request.getRequestURL().toString());
        log.info("HTTP   : {}", request.getMethod());
        log.info("Class  : {}.{}", proceedingJoinPoint.getSignature().getDeclaringTypeName(), proceedingJoinPoint.getSignature().getName());
        log.info("IP     : {}", request.getRemoteAddr());
        log.info("Args   : {}", Arrays.toString(proceedingJoinPoint.getArgs()));

        Object result = proceedingJoinPoint.proceed();

        // 记录返回内容和耗时
        log.info("Result : {}", result);
        log.info("Time   : {} ms", System.currentTimeMillis() - startTime);
        log.info("==============  End Request  ==============");

        return result;
    }
}