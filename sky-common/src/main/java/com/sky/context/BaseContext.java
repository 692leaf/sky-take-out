package com.sky.context;

/**
 * 是一个操作ThreadLocal的工具类，用于在线程之间传递上下文信息。
 * 可以设置获取和删除值
 */

public class BaseContext {

    public static ThreadLocal<Long> threadLocal = new ThreadLocal<>();

    public static void setCurrentId(Long id) {
        threadLocal.set(id);
    }

    public static Long getCurrentId() {
        return threadLocal.get();
    }

        public static void removeCurrentId() {
        threadLocal.remove();
    }

}
