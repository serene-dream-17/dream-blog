package com.serenedream.blog.util;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.json.JSONObject;
import cn.hutool.jwt.JWT;
import cn.hutool.jwt.JWTPayload;
import cn.hutool.jwt.JWTUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/14 : 10:33
 * @Explanation: 生成 JWT token，校验 token，从 token 中获取对应的用户数据
 */
@Component
public class JwtUtil {
    @Value("${jwt.secret}")
    private String key;
    @Value("${jwt.expiration}")
    private int expiration;

    // 生成Token
    public String generateToken(String userNo, String username, String roleCode) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("userNO", userNo);
        payload.put("username", username);
        payload.put("roleCode", roleCode);

        DateTime now = DateTime.now();
        DateTime expire = now.offsetNew(DateField.MONTH, expiration);

        payload.put(JWTPayload.ISSUED_AT, now);
        payload.put(JWTPayload.NOT_BEFORE, now);
        payload.put(JWTPayload.EXPIRES_AT, expire);

        String token = JWTUtil.createToken(payload, key.getBytes());

        return token;
    }

    // 校验 token
    public boolean validate(String token) {
        try {
            JWT jwt = JWTUtil.parseToken(token).setKey(key.getBytes());
            // 1. verify() 校验签名（验证密钥是否正确）
            // 2. validate(0) 校验时间（验证是否过期）
            return jwt.verify() && jwt.validate(0);
        } catch (Exception e) {
            // 解析异常或校验失败
            return false;
        }
    }

    public JSONObject getJSONObject(String token) {
        JWT jwt = JWTUtil.parseToken(token).setKey(key.getBytes());
        JSONObject payloads = jwt.getPayloads();

        // 返回给前端之前，删除额外增加的几个时间值
        payloads.remove(JWTPayload.ISSUED_AT);
        payloads.remove(JWTPayload.NOT_BEFORE);
        payloads.remove(JWTPayload.EXPIRES_AT);

        return payloads;
    }

    /**
     * 2. 刷新 Token (你的 refreshToken 方法)
     * 逻辑：解析旧 Token -> 拿到用户信息 -> 重新生成一个新的 Token
     */
    public String refreshToken(String oldToken) {
        // 先解析旧 Token (这里注意：刷新时通常允许旧 Token 刚过期不久)
        JWT jwt = JWTUtil.parseToken(oldToken).setKey(key.getBytes());

        // 校验签名（不管有没有过期，签名必须得对）
        if (!jwt.verify()) {
            return null;
        }

        JSONObject payloads = jwt.getPayloads();

        // 从旧 Payload 中提取信息
        String userNo = payloads.getStr("userNo");
        String username = payloads.getStr("username");
        String roleCode = payloads.getStr("roleCode");

        // 调用之前的生成方法，产生一个过期时间刷新的新 Token
        return generateToken(userNo, username, roleCode);
    }

    public String getUsernameByToken(String token) {
        // 先解析旧 Token (这里注意：刷新时通常允许旧 Token 刚过期不久)
        JWT jwt = JWTUtil.parseToken(token).setKey(key.getBytes());

        // 校验签名（不管有没有过期，签名必须得对）
        if (!jwt.verify()) {
            return null;
        }

        JSONObject payloads = jwt.getPayloads();

        return payloads.getStr("username");
    }

    public String getUseRoleCodeByToken(String token) {
        // 先解析旧 Token (这里注意：刷新时通常允许旧 Token 刚过期不久)
        JWT jwt = JWTUtil.parseToken(token).setKey(key.getBytes());

        // 校验签名（不管有没有过期，签名必须得对）
        if (!jwt.verify()) {
            return null;
        }

        JSONObject payloads = jwt.getPayloads();

        return payloads.getStr("roleCode");
    }
}
