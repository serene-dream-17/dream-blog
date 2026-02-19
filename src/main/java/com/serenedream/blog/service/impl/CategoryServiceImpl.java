package com.serenedream.blog.service.impl;

import com.serenedream.blog.mapper.CategoryMapper;
import com.serenedream.blog.service.CategoryService;
import com.serenedream.blog.vo.CategoryVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/17 : 14:24
 * @Explanation:
 */
@Service
@Slf4j
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    CategoryMapper categoryMapper;

    @Override
    public List<CategoryVO> categoryList() {
        return categoryMapper.categoryList();
    }
}
