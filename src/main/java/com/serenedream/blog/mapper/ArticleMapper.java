package com.serenedream.blog.mapper;

import com.serenedream.blog.vo.ArticleListVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/13 : 10:08
 * @Explanation: 文章相关的 Mapper
 */
public interface ArticleMapper {
    List<ArticleListVO> list(@Param("page") int page, @Param("len") int length);

    List<ArticleListVO> selectLikeTSC(@Param("page") int page, @Param("len") int length, @Param("query") String query);

    List<ArticleListVO> selectByCategory(@Param("page") int page, @Param("len") int length, @Param("category") String category);
}
