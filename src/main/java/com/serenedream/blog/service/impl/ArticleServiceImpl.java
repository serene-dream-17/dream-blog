package com.serenedream.blog.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.serenedream.blog.dto.ArticleDeleteDTO;
import com.serenedream.blog.dto.ArticlePublishDTO;
import com.serenedream.blog.dto.ArticleUpdateDTO;
import com.serenedream.blog.entity.Article;
import com.serenedream.blog.entity.Category;
import com.serenedream.blog.mapper.ArticleMapper;
import com.serenedream.blog.mapper.CategoryMapper;
import com.serenedream.blog.service.ArticleService;
import com.serenedream.blog.util.JwtUtil;
import com.serenedream.blog.vo.ArticleDetailVO;
import com.serenedream.blog.vo.ArticleListVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/13 : 10:07
 * @Explanation: ArticleService 实现类
 */
@Service
@Slf4j
public class ArticleServiceImpl implements ArticleService {
    @Autowired
    ArticleMapper articleMapper;

    @Autowired
    CategoryMapper categoryMapper;

    @Autowired
    JwtUtil jwtUtil;

    @Override
    public List<ArticleListVO> list(int page, int length) {
        List<ArticleListVO> list = articleMapper.list(page, length);
        return list;
    }

    @Override
    public List<ArticleListVO> queryList(int page, int length, String query) {
        List<ArticleListVO> queryList = articleMapper.selectLikeTSC(page, length, query);
        return queryList;
    }

    @Override
    public List<ArticleListVO> queryListByCategory(int page, int length, String category) {
        List<ArticleListVO> queryListByCategory = articleMapper.selectByCategory(page, length, category);
        return queryListByCategory;
    }

    @Override
    public ArticleDetailVO getDetail(String articleNo) {
        ArticleDetailVO article = articleMapper.selectById(articleNo);
        if (article == null) {
            return null;
        }
        return article;
    }

    @Transactional
    @Override
    public int articlePublish(ArticlePublishDTO articleDTO) {
        Article article = BeanUtil.copyProperties(articleDTO, Article.class);
        article.setArticleNo(IdUtil.fastSimpleUUID());
        article.setUserNo(jwtUtil.getUserNoByToken(articleDTO.getUserToken()));

        System.out.println("article = " + article);

        int result = articleMapper.articlePublish(article);

        if (result > 0) {
            // 1. 获取当前分类对象
            Category cat = categoryMapper.selectByNo(articleDTO.getCategoryNo());

            if (cat != null && cat.getPath() != null) {
                // 2. 解析 path，例如 "/C001/C00102/" -> 拿到 ["C001", "C00102"]
                // 注意：这里不再转为 Long，直接收集为 String 列表
                List<String> categoryNos = Arrays.stream(cat.getPath().split("/"))
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.toList());

                // 3. 执行批量 +1（按 category_no 更新）
                if (!categoryNos.isEmpty()) {
                    categoryMapper.increaseArticleCountBatch(categoryNos);
                }
            }
        }


        return result;
    }

    @Override
    public int articleUpdate(ArticleUpdateDTO articleDTO) {
        Article article = BeanUtil.copyProperties(articleDTO, Article.class);
        return articleMapper.articleUpdate(article);
    }

    @Override
    public int articleDelete(String articleNo, String authNo) {
        return articleMapper.articleDelete(articleNo, authNo);
    }

    @Override
    public Article selectByArticleNo(String articleNo) {
        return articleMapper.selectByArticleNo(articleNo);
    }

    @Override
    public List<ArticleListVO> selectByUserNo(int page, int length, String userNo) {
        List<ArticleListVO> articleListVOS = articleMapper.selectByUserNo(page, length, userNo);
        for (ArticleListVO articleListVO : articleListVOS) {
            System.out.println("articleListVO = " + articleListVO);
        }
        return articleListVOS;
    }
}
