package com.serenedream.blog.controller;

import com.serenedream.blog.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/17 : 14:23
 * @Explanation:
 */
@RequestMapping("category")
@RestController
public class CategoryController {
    @Autowired
    CategoryService categoryService;

}
