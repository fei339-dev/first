package com.md.basePlatform.common;

/**
 * 统一响应结果封装
 */
public class Result<T> {

    /** 状态码 */
    private int code;

    /** 提示信息 */
    private String msg;

    /** 兼容前端的 message 字段 */
    private String message;

    /** 数据 */
    private T data;

    private Result() {
    }

    private Result(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.message = msg;
        this.data = data;
    }

    /**
     * 成功响应（带数据）
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(0, "操作成功", data);
    }

    /**
     * 成功响应（无数据）
     */
    public static <T> Result<T> success() {
        return new Result<>(0, "操作成功", null);
    }

    /**
     * 失败响应
     */
    public static <T> Result<T> error(int code, String msg) {
        return new Result<>(code, msg, null);
    }

    /**
     * 失败响应（默认错误码）
     */
    public static <T> Result<T> error(String msg) {
        return new Result<>(1, msg, null);
    }

    // ===== Getters =====

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public String getMessage() {
        return message;
    }

    public void setMsg(String msg) {
        this.msg = msg;
        this.message = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
