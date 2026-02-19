package com.serenedream.blog.controller;

import com.serenedream.blog.common.Result;
import com.serenedream.blog.service.CategoryService;
import com.serenedream.blog.vo.CategoryVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/17 : 14:23
 * @Explanation:
 */
@RequestMapping("category")
@RestController
@Slf4j
public class CategoryController {
    @Autowired
    CategoryService categoryService;

    @GetMapping("list")
    public Result<List<CategoryVO>> categoryList() {
        List<CategoryVO> vo = categoryService.categoryList();
        return Result.success(vo, "分类查询成功");
    }
}
