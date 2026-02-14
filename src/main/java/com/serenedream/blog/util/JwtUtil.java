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
    public String generateToken(String userNo, String username, String email) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("userNO", userNo);
        payload.put("username", username);
        payload.put("email", email);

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
        JWT jwt = JWTUtil.parseToken(token).setKey(key.getBytes());
        boolean validate = jwt.validate(0);
        return validate;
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
}
