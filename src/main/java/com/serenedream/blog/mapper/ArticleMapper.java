package com.serenedream.blog.mapper;

import com.serenedream.blog.entity.Article;
import com.serenedream.blog.vo.ArticleDetailVO;
import com.serenedream.blog.vo.ArticleListVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/13 : 10:08
 * @Explanation: 文章相关的 Mapper
 */
@Mapper
public interface ArticleMapper {
    List<ArticleListVO> list(@Param("page") int page, @Param("len") int length);

    List<ArticleListVO> selectLikeTSC(@Param("page") int page, @Param("len") int length, @Param("query") String query);

    List<ArticleListVO> selectByCategory(@Param("page") int page, @Param("len") int length, @Param("category") String category);

    ArticleDetailVO selectById(@Param("articleNo") String articleNo);

    Article selectByArticleNo(@Param("articleNo") String articleNo);

    int articlePublish(@Param("article") Article article);

    int articleUpdate(@Param("article") Article article);

    int articleDelete(@Param("articleNo") String articleNo, @Param("authNo") String authNo);

    List<ArticleListVO> selectByUserNo(@Param("page") int page, @Param("len") int length, @Param("userNo") String userNo);
}
