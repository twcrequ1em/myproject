package com.example.common;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtIntercepter())
                .addPathPatterns("/**")
                .excludePathPatterns("/login","/register","/files/download/**");
    }

    @Bean
    public JWTInterceptor jwtIntercepter(){
        return new JWTInterceptor();
    }
}
