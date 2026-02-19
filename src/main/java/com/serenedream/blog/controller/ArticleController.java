package com.serenedream.blog.controller;

import com.serenedream.blog.common.Result;
import com.serenedream.blog.dto.ArticleDeleteDTO;
import com.serenedream.blog.dto.ArticlePublishDTO;
import com.serenedream.blog.dto.ArticleUpdateDTO;
import com.serenedream.blog.service.ArticleService;
import com.serenedream.blog.service.UserService;
import com.serenedream.blog.util.JwtUtil;
import com.serenedream.blog.vo.ArticleDetailVO;
import com.serenedream.blog.vo.ArticleListVO;
import com.serenedream.blog.vo.PageListVO;
import com.serenedream.blog.vo.UserVO;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 22:34
 * @Explanation: 对文章相关的方法，比如文章的增删改查之类的
 */
@RequestMapping("article")
@RestController
@Slf4j
public class ArticleController {
    @Autowired
    ArticleService articleService;

    @Autowired
    UserService userService;

    @Autowired
    JwtUtil jwtUtil;

    /**
     * 根据页和每页的数量显示文章列表
     *
     * @param page   查找第几页的文章
     * @param length 一页中会存储多少篇文章
     * @return 返回文章数据
     */
    @GetMapping("list")
    public Result<PageListVO<ArticleListVO>> list(@RequestParam(value = "page", defaultValue = "0") int page,
                                   @RequestParam(value = "len", defaultValue = "10") int length) {
        List<ArticleListVO> list = articleService.list(page, length);

        PageListVO<ArticleListVO> pageListVO = new PageListVO<>();
        pageListVO.setTotal(list.size());
        pageListVO.setList(list);

        return Result.success(pageListVO, "列表显示");
    }

    /**
     *
     * @param page   查找第几页的文章
     * @param length 一页中会存储多少篇文章
     * @param query  通过 title/summery/content 进行模糊查询
     * @return 返回文章数据
     */
    @GetMapping("search")
    public Result<PageListVO<ArticleListVO>> queryList(@RequestParam(value = "page", defaultValue = "0") int page,
                                                 @RequestParam(value = "len", defaultValue = "10") int length,
                                                 @RequestParam("q") String query) {
        List<ArticleListVO> queryList = articleService.queryList(page, length, query);

        PageListVO<ArticleListVO> pageListVO = new PageListVO<>();
        pageListVO.setTotal(queryList.size());
        pageListVO.setList(queryList);

        return Result.success(pageListVO, "列表显示");
    }

    @GetMapping("search-category")
    public Result<PageListVO<ArticleListVO>> queryListByCategory(@RequestParam(value = "page", defaultValue = "0") int page,
                                                           @RequestParam(value = "len", defaultValue = "10") int length,
                                                           @RequestParam("category") String category) {
        List<ArticleListVO> queryListByCategory = articleService.queryListByCategory(page, length, category);

        PageListVO<ArticleListVO> pageListVO = new PageListVO<>();
        pageListVO.setTotal(queryListByCategory.size());
        pageListVO.setList(queryListByCategory);

        return Result.success(pageListVO, "列表显示");
    }

    /**
     * 根据ID获取文章详情
     */
    @GetMapping("detail/{article_no}")
    public Result<ArticleDetailVO> getDetail(@PathVariable("article_no") String articleNo) {
        ArticleDetailVO detail = articleService.getDetail(articleNo);
        if (detail == null) {
            Result.error(null, "无法找到");
        }
        return Result.success(detail, "查询成功");
    }

    /**
     * 发布文章
     */
    @PostMapping("publish")
    public Result<Void> articlePublish(@RequestBody ArticlePublishDTO articleDTO) {
        boolean validate = jwtUtil.validate(articleDTO.getUserToken());
        if (!validate){
            return Result.error(null, "token 已过期");
        }

        int articlePublish = articleService.articlePublish(articleDTO);
        if (articlePublish > 0) {
            return Result.success(null, "发布成功");
        } else {
            return Result.error(null, "发布失败");
        }

    }

    /**
     * 修改文章
     */
    @PutMapping("update")
    public Result<Void> articleUpdate(@RequestBody ArticleUpdateDTO articleDTO) {
        boolean validate = jwtUtil.validate(articleDTO.getUserToken());
        if (!validate){
            return Result.error(null, "token 已过期");
        }

        int articleUpdate = articleService.articleUpdate(articleDTO);
        if (articleUpdate > 0) {
            return Result.success(null, "更新成功");
        } else {
            return Result.error(null, "更新失败");
        }
    }

    /**
     * 删除文章
     */
    @DeleteMapping("delete")
    public Result<Void> articleDelete(@RequestBody ArticleDeleteDTO articleDeleteDTO) {
        String userToken = articleDeleteDTO.getUserToken();

        boolean validate = jwtUtil.validate(userToken);
        if (!validate){
            return Result.error(null, "token 已过期");
        }

        String usernameByToken = jwtUtil.getUsernameByToken(userToken);

        UserVO user = userService.getUserByUsername(usernameByToken);

        List<String> useRoleCodeByToken = jwtUtil.getRoleCodesByToken(userToken);

        if (!useRoleCodeByToken.contains("ADMIN") || Objects.equals(usernameByToken, user.getUsername())){
            return Result.error(null, "暂无权限");
        }

        int articleDelete = articleService.articleDelete(articleDeleteDTO.getArticleNo(), user.getUserNo());
        if (articleDelete > 0) {
            return Result.success(null, "删除成功");
        } else {
            return Result.error(null, "删除失败");
        }
    }

    @GetMapping("personal-homepage")
    public Result<PageListVO<ArticleListVO>> personalHomepage(@RequestParam(value = "page", defaultValue = "0") int page,
                                                              @RequestParam(value = "len", defaultValue = "10") int length,
                                                              HttpServletRequest request){
        String auth = request.getHeader("Authorization");
        String token = auth.substring(7);

        boolean validate = jwtUtil.validate(token);
        if (!validate) {
            return Result.error(null, "token 已过期");
        }

        List<ArticleListVO> vo = articleService.selectByUserNo(page, length, jwtUtil.getUserNoByToken(token));
        PageListVO<ArticleListVO> pageListVO = new PageListVO<>();
        pageListVO.setTotal(vo.size());
        pageListVO.setList(vo);
        return Result.success(pageListVO, "根据 UserNo 查找对应的文章");
    }
}
