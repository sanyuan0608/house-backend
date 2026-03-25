package com.house.utils;

public class BaseContext {
    private static ThreadLocal<Long> threadLocal = new ThreadLocal<>();

    // 存入 ID
    public static void setCurrentId(Long id) {
        threadLocal.set(id);
    }

    // 获取 ID
    public static Long getCurrentId() {
        return threadLocal.get();
    }

    // 移除 ID（防止内存泄漏）
    public static void removeCurrentId() {
        threadLocal.remove();
    }
}
