package org.example.server;


public class ApplicationContextHolder {
    public static final ThreadLocal<ApplicationContext> contextHolder = new ThreadLocal<>();

    public static void set(ApplicationContext applicationContext) {
        contextHolder.set(applicationContext);
    }

    public static ApplicationContext get() {
        return contextHolder.get();
    }
    public static void clear() {
        contextHolder.remove();
    }

}
