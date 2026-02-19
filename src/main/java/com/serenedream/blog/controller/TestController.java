package com.serenedream.blog.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/11 : 18:27
 * @Explanation: 测试后端接口连接是否有问题
 */
@RequestMapping("test")
@RestController
@Slf4j
public class TestController {
    @GetMapping("")
    public String test(){
        return "JSON 能够正常显示";
    }
}
