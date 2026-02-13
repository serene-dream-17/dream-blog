package com.serenedream.blog.controller;

import com.serenedream.blog.common.Result;
import com.serenedream.blog.service.ArticleService;
import com.serenedream.blog.vo.ArticleListVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 22:34
 * @Explanation: 对文章相关的方法，比如文章的增删改查之类的
 */
@RequestMapping("article")
@RestController
public class ArticleController {
    @Autowired
    ArticleService articleService;

    /**
     * 根据页和每页的数量显示文章列表
     *
     * @param page   查找第几页的文章
     * @param length 一页中会存储多少篇文章
     * @return 返回文章数据
     */
    @GetMapping("list?{page}&{len}")
    public Result<List<ArticleListVO>> list(@PathVariable("page") String page, @PathVariable("len") String length) {
        List<ArticleListVO> list = articleService.list(page, length);
        return Result.success(list, "列表显示");
    }
}
