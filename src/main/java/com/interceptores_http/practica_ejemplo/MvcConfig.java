package com.interceptores_http.practica_ejemplo;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.interceptores_http.practica_ejemplo.interceptors.LoadingTimeInterceptor;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

    private HandlerInterceptor timeInterceptor;

    public MvcConfig(
            @Qualifier("loadingTimeInterceptor") org.springframework.web.servlet.HandlerInterceptor handlerInterceptor) {
        timeInterceptor = handlerInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(timeInterceptor).addPathPatterns("/app/foo");
    }

}
