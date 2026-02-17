package com.serenedream.blog.mapper;

import com.serenedream.blog.entity.Category;
import com.serenedream.blog.vo.CategoryVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/17 : 14:27
 * @Explanation: 与数据库进行查询相关的 mapper
 */
@Mapper
public interface CategoryMapper {
    List<CategoryVO> categoryList();

    Category selectByNo(@Param("categoryNo") String categoryNo);

    int increaseArticleCountBatch(@Param("ids") List<Long> ids);
}
