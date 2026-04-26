package com.luruoyang.takeaway.utils;

import lombok.Data;

@Data
public class R<T> {

    private Integer code;
    private String msg;
    private T data;

    private R() {
    }

    private R(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public static <T> R<T> ok() {
        return new R<>(200, "操作成功", null);
    }

    public static <T> R<T> ok(T data) {
        return new R<>(200, "操作成功", data);
    }

    public static <T> R<T> ok(String msg, T data) {
        return new R<>(200, msg, data);
    }

    public static <T> R<T> fail() {
        return new R<>(500, "操作失败", null);
    }

    public static <T> R<T> fail(String msg) {
        return new R<>(500, msg, null);
    }

    public static <T> R<T> fail(Integer code, String msg) {
        return new R<>(code, msg, null);
    }

    public R<T> code(Integer code) {
        this.code = code;
        return this;
    }

    public R<T> msg(String msg) {
        this.msg = msg;
        return this;
    }

    public R<T> data(T data) {
        this.data = data;
        return this;
    }

    public static <T> R<T> badRequest(String msg) {
        return new R<>(400, msg, null);
    }

    public static <T> R<T> unauthorized() {
        return new R<>(401, "未登录或token失效", null);
    }

    public static <T> R<T> forbidden() {
        return new R<>(403, "权限不足", null);
    }

    public static <T> R<T> notFound() {
        return new R<>(404, "资源不存在", null);
    }
}