package com.serenedream.blog.util;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.json.JSONObject;
import cn.hutool.jwt.JWT;
import cn.hutool.jwt.JWTPayload;
import cn.hutool.jwt.JWTUtil;
import com.serenedream.blog.vo.PermissionVO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class JwtUtil {
    @Value("${jwt.secret}")
    private String key;
    @Value("${jwt.expiration}")
    private int expiration;

    // 定义常量防止 Key 写错
    private static final String KEY_USER_NO = "userNo";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_ROLES = "roleCode";
    private static final String KEY_PERMISSIONS = "permissions";

    // 生成Token
    public String generateToken(String userNo, String username, List<String> roleCode, List<PermissionVO> permissions) {
        Map<String, Object> payload = new HashMap<>();
        payload.put(KEY_USER_NO, userNo);
        payload.put(KEY_USERNAME, username);
        payload.put(KEY_ROLES, roleCode);
        payload.put(KEY_PERMISSIONS, permissions);

        DateTime now = DateTime.now();
        // 如果 expiration 的单位是月，建议确认业务需求。通常建议用 DateField.DAY 或 HOUR
        DateTime expire = now.offsetNew(DateField.MONTH, expiration);

        payload.put(JWTPayload.ISSUED_AT, now);
        payload.put(JWTPayload.NOT_BEFORE, now);
        payload.put(JWTPayload.EXPIRES_AT, expire);

        return JWTUtil.createToken(payload, key.getBytes());
    }

    // 校验 token 有效性
    public boolean validate(String token) {
        try {
            JWT jwt = JWTUtil.parseToken(token).setKey(key.getBytes());
            return jwt.verify() && jwt.validate(0);
        } catch (Exception e) {
            return false;
        }
    }

    // 获取并解析 Payload (带安全校验)
    public JSONObject getJSONObject(String token) {
        try {
            JWT jwt = JWTUtil.parseToken(token).setKey(key.getBytes());
            // 签名不对直接返回空
            if (!jwt.verify()) return null;

            JSONObject payloads = jwt.getPayloads();
            // 移除时间戳，只保留业务数据
            payloads.remove(JWTPayload.ISSUED_AT);
            payloads.remove(JWTPayload.NOT_BEFORE);
            payloads.remove(JWTPayload.EXPIRES_AT);
            return payloads;
        } catch (Exception e) {
            return null;
        }
    }

    // 刷新 Token
    public String refreshToken(String oldToken) {
        // 直接利用封装好的方法
        JSONObject payloads = getJSONObject(oldToken);
        if (payloads == null) return null;

        // 提取信息 (修正了之前大小写不一致的问题)
        String userNo = payloads.getStr(KEY_USER_NO);
        String username = payloads.getStr(KEY_USERNAME);
        List<String> roleCode = payloads.getBeanList(KEY_ROLES, String.class);
        List<PermissionVO> permissions = payloads.getBeanList(KEY_PERMISSIONS, PermissionVO.class);

        return generateToken(userNo, username, roleCode, permissions);
    }

    // 获取用户 no
    public String getUserNoByToken(String token) {
        JSONObject payloads = getJSONObject(token);
        return payloads != null ? payloads.getStr(KEY_USER_NO) : null;
    }

    // 获取用户名
    public String getUsernameByToken(String token) {
        JSONObject payloads = getJSONObject(token);
        return payloads != null ? payloads.getStr(KEY_USERNAME) : null;
    }

    // 获取角色列表 (修正了返回值类型)
    public List<String> getRoleCodesByToken(String token) {
        JSONObject payloads = getJSONObject(token);
        return payloads != null ? payloads.getBeanList(KEY_ROLES, String.class) : null;
    }

    // 获取权限列表
    public List<String> getPermissionsByToken(String token) {
        JSONObject payloads = getJSONObject(token);
        return payloads != null ? payloads.getBeanList(KEY_PERMISSIONS, String.class) : null;
    }
}