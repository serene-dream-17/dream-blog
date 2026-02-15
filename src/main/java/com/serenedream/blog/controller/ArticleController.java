package com.serenedream.blog.controller;

import com.serenedream.blog.common.Result;
import com.serenedream.blog.service.ArticleService;
import com.serenedream.blog.vo.ArticleListVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
    @GetMapping("list")
    public Result<List<ArticleListVO>> list(@RequestParam(value = "page", defaultValue = "0") int page,
                                            @RequestParam(value = "len", defaultValue = "10") int length) {
        List<ArticleListVO> list = articleService.list(page, length);
        return Result.success(list, "列表显示");
    }

    /**
     *
     * @param page   查找第几页的文章
     * @param length 一页中会存储多少篇文章
     * @param query  通过 title/summery/content 进行模糊查询
     * @return 返回文章数据
     */
    @GetMapping("search")
    public Result<List<ArticleListVO>> queryList(@RequestParam(value = "page", defaultValue = "0") int page,
                                                 @RequestParam(value = "len", defaultValue = "10") int length,
                                                 @RequestParam("q") String query) {
        List<ArticleListVO> queryList = articleService.queryList(page, length, query);
        return Result.success(queryList, "列表显示");
    }

    @GetMapping("search-category")
    public Result<List<ArticleListVO>> queryListByCategory(@RequestParam(value = "page", defaultValue = "0") int page,
                                                           @RequestParam(value = "len", defaultValue = "10") int length,
                                                           @RequestParam("category") String category) {
        List<ArticleListVO> queryListByCategory = articleService.queryListByCategory(page, length, category);
        return Result.success(queryListByCategory, "列表显示");
    }
}
