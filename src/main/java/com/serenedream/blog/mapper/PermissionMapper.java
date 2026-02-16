package com.serenedream.blog.mapper;

import com.serenedream.blog.vo.PermissionVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/16 : 17:27
 * @Explanation: 对数据库表中的 Permission 进行对应的操作
 */
@Mapper
public interface PermissionMapper {

    List<PermissionVO> getPermissionByUserNo(@Param("userNo") String userNo);
}
