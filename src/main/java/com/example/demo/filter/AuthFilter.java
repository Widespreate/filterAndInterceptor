// package com.example.demo.filter;

// import jakarta.servlet.*;
// import jakarta.servlet.http.HttpServletRequest;
// import jakarta.servlet.http.HttpServletResponse;
// import lombok.extern.slf4j.Slf4j;
// import org.springframework.stereotype.Component;

// import java.io.IOException;
// import java.io.PrintWriter;

// @Component
// @Slf4j
// public class AuthFilter implements Filter {

//     private static final String[] IGNORE_PATHS = {"/api/users/", "/swagger-ui", "/v3/api-docs"};

//     @Override
//     public void init(FilterConfig filterConfig) throws ServletException {
//         log.info("AuthFilter 初始化");
//     }

//     @Override
//     public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
//         HttpServletRequest request = (HttpServletRequest) servletRequest;
//         HttpServletResponse response = (HttpServletResponse) servletResponse;

//         String requestURI = request.getRequestURI();
//         log.info("AuthFilter 检查路径: {}", requestURI);

//         boolean shouldIgnore = false;
//         for (String path : IGNORE_PATHS) {
//             if (requestURI.startsWith(path)) {
//                 shouldIgnore = true;
//                 break;
//             }
//         }

//         if (shouldIgnore) {
//             filterChain.doFilter(request, response);
//             return;
//         }

//         String token = request.getHeader("Authorization");
//         if (token != null && token.startsWith("Bearer ")) {
//             log.info("Token 验证通过");
//             filterChain.doFilter(request, response);
//         } else {
//             log.warn("未授权访问: {}", requestURI);
//             response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//             response.setContentType("application/json;charset=UTF-8");

//             PrintWriter writer = response.getWriter();
//             writer.write("{\"code\": 401, \"message\": \"未授权，请先登录\"}");
//         }
//     }

//     @Override
//     public void destroy() {
//         log.info("AuthFilter 销毁");
//     }
// }
