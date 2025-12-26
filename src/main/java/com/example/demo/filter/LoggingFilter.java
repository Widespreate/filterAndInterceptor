// package com.example.demo.filter;

// import jakarta.servlet.*;
// import jakarta.servlet.http.HttpServletRequest;
// import lombok.extern.slf4j.Slf4j;
// import org.springframework.stereotype.Component;

// import java.io.IOException;
// import java.time.LocalDateTime;
// import java.util.UUID;

// @Component
// @Slf4j
// public class LoggingFilter implements Filter {

//     @Override
//     public void init(FilterConfig filterConfig) throws ServletException {
//         log.info("LoggingFilter 初始化");
//     }

//     @Override
//     public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
//         HttpServletRequest request = (HttpServletRequest) servletRequest;
//         String traceId = UUID.randomUUID().toString().substring(0, 8);
//         long startTime = System.currentTimeMillis();

//         log.info("=== 请求开始 ===");
//         log.info("TraceId: {}", traceId);
//         log.info("请求URL: {}", request.getRequestURL());
//         log.info("请求方法: {}", request.getMethod());
//         log.info("请求时间: {}", LocalDateTime.now());

//         filterChain.doFilter(servletRequest, servletResponse);

//         long endTime = System.currentTimeMillis();
//         log.info("请求耗时: {}ms", endTime - startTime);
//         log.info("=== 请求结束 ===\n");
//     }

//     @Override
//     public void destroy() {
//         log.info("LoggingFilter 销毁");
//     }
// }
