package com.serenedream.blog.mapper;

import com.serenedream.blog.vo.RoleVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/16 : 14:09
 * @Explanation: 从数据库中查询角色信息
 */
@Mapper
public interface RoleMapper {
    List<RoleVO> selectRoleByUserNo(@Param("userNo") String userNo);

    List<String> getRoleCodeByUserNo(@Param("userNo") String userNo);
}
