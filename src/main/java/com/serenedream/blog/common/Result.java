package com.serenedream.blog.common;

import lombok.Data;


/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 18:24
 * @Explanation: 用于包装向前端返回的信息
 */
@Data
public class Result<T> {
    private int code;
    private String message;
    private T data;
    private Long time;

    public Result() {
        this.time = System.nanoTime();
    }

    /**
     * 向前端发送成功的方法，参数包含需要向前端发送的数据以及额外的信息
     *
     * @param data    包装类需要包装给前端的数据
     * @param message 向前端传输除去数据以外的额外信息
     * @return 包装类本身
     */
    public static <T> Result<T> success(T data, String message) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage(message);
        result.setData(data);
        return result;
    }

    /**
     * 向前端发送成功的方法，参数包含除去成功外额外的信息
     *
     * @param message 向前端传输除去成功外额外信息
     * @return 包装类本身
     */
    public static <T> Result<T> success(String message) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage(message);
        return result;
    }

    /**
     * 向前端发送成功的方法
     *
     * @return 包装类本身
     */
    public static <T> Result<T> success() {
        Result<T> result = new Result<>();
        result.setCode(200);
        return result;
    }

    /**
     * 向前端发送失败的方法，参数包含需要向前端发送的数据以及额外的信息
     *
     * @param data    包装类需要包装给前端的数据
     * @param message 向前端传输除去数据以外的额外信息
     * @return 包装类本身
     */
    public static <T> Result<T> error(T data, String message) {
        Result<T> result = new Result<>();
        result.setCode(500);
        result.setMessage(message);
        result.setData(data);
        return result;
    }

    /**
     * 向前端发送失败的方法，参数包含除去成功外额外的信息
     *
     * @param message 向前端传输除去成功外额外信息
     * @return 包装类本身
     */
    public static <T> Result<T> error(String message) {
        Result<T> result = new Result<>();
        result.setCode(500);
        result.setMessage(message);
        return result;
    }

    /**
     * 向前端发送失败的方法
     *
     * @return 包装类本身
     */
    public static <T> Result<T> error() {
        Result<T> result = new Result<>();
        result.setCode(500);
        return result;
    }
}
