package com.house.interceptor;

import com.house.utils.BaseContext;
import com.house.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 令牌校验拦截器
 */
@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String requestURI = request.getRequestURI();

        if(requestURI.contains("/login")) {
            log.info("登录请求");
            return true;
        }

        String token = request.getHeader("token");
        if(token == null || token.isEmpty()) {
            log.info("令牌为空, 响应401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        try {
            JwtUtils.parseToken(token);
        } catch (Exception e) {
            log.info("令牌解析失败, 响应401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        log.info("令牌解析成功, 放行");


        try {
            // 假设你的 JwtUtils.parseToken 返回的是 Claims 对象
            Claims claims = JwtUtils.parseToken(token);
            // 从 claims 中获取登录时存进去的 id (注意键名要和登录生成时一致)
            Long userId = Long.valueOf(claims.get("id").toString());

            // 【核心步骤】将解析出来的 ID 存入工具类
            BaseContext.setCurrentId(userId);

            log.info("令牌解析成功，用户ID为: {}, 放行", userId);
        } catch (Exception e) {
            log.info("令牌解析失败, 响应401");
            response.setStatus(401);
            return false;
        }

        return true;
    }
}
