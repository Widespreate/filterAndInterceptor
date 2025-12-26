package com.example.demo.myinterceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
@Slf4j
public class AuthInterceptor implements HandlerInterceptor {

    private static final String[] IGNORE_PATHS = {"/api/users/", "/swagger-ui", "/v3/api-docs", "/error"};

    private static final String AUTHORIZATION = "Authorization";
    private static final String BEARER = "Bearer ";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String requestURI = request.getRequestURI();

        log.info("AuthInterceptor 检查路径: {}", requestURI);

        boolean shouldIgnore = false;
        for (String path : IGNORE_PATHS) {
            if (requestURI.startsWith(path)) {
                shouldIgnore = true;
                break;
            }
        }

        if (shouldIgnore) {
            log.debug("路径 {} 放行", requestURI);
            return true;
        }

        String token = request.getHeader(AUTHORIZATION);

        if (token != null && token.startsWith(BEARER)) {
            String actualToken = token.substring(BEARER.length());
            log.info("Token 验证通过，用户标识: {}", actualToken);
            request.setAttribute("currentUser", actualToken);
            return true;
        }

        log.warn("未授权访问: {}", requestURI);
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        Map<String, Object> result = new HashMap<>();
        result.put("code", 401);
        result.put("message", "未授权，请先登录");
        result.put("path", requestURI);

        ObjectMapper objectMapper = new ObjectMapper();
        response.getWriter().write(objectMapper.writeValueAsString(result));

        return false;
    }
}
