package com.house.config;

import com.house.interceptor.DemoInterceptor;
import com.house.interceptor.TokenInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 拦截器配置类
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private TokenInterceptor tokenInterceptor;


    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(tokenInterceptor)
                .addPathPatterns("/**")  // 拦截所有请求
                .excludePathPatterns("/login")
                .excludePathPatterns("/pic/**")// 排除登录
                .excludePathPatterns("/register"); // 【关键：加上这一行，放行注册接口】

    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 当访问路径包含 /pic/ 时，去对应的物理路径找图片
        registry.addResourceHandler("/pic/**")
                .addResourceLocations("file:/Users/sanyuan/Documents/Java Study/house-rent/src/main/resources/picture/");
    }
}
