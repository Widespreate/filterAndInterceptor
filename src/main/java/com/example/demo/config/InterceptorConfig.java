package com.example.demo.config;

 
import com.example.demo.myinterceptor.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class InterceptorConfig implements WebMvcConfigurer {

    @Autowired
    private LoggingInterceptor loggingInterceptor;

    @Autowired
    private AuthInterceptor authInterceptor;

    @Autowired
    private TestIntercepter testInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(testInterceptor)
                .addPathPatterns("/**")
                .order(1);
//order() 用于指定拦截器的 执行顺序 ，数字越小优先级越高。

        // registry.addInterceptor(loggingInterceptor)
        //         .addPathPatterns("/**")
        //         .order(1);

        // registry.addInterceptor(authInterceptor)
        //         .addPathPatterns("/**")
        //         .excludePathPatterns(
        //                 "/api/users/**",
        //                 "/swagger-ui/**",
        //                 "/v3/api-docs/**",
        //                 "/error"
        //         )
        //         .order(2);
    }
}
