package com.serenedream.blog.vo;

import lombok.Data;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/15 : 16:37
 * @Explanation:
 */
@Data
public class PageListVO<T> {
    private long total;
    private List<T> list;
}
