package com.jiajiao.config;


import com.jiajiao.utils.JwtInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.MultipartConfigFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.servlet.MultipartConfigElement;
import java.io.File;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private AppConfig appConfig;

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Autowired
    @Lazy
    private JwtInterceptor jwtInterceptor;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // 先为静态资源单独配置
        registry.addMapping("/jiajiao/**")
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "HEAD")  // 静态资源只需要GET和HEAD
                .allowedHeaders("*")
                .allowCredentials(false);  // 静态资源不需要凭证

        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/auth/**", "/error", "/favicon.ico","/jiajiao/**" );

    }


    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 访问路径映射到实际存储路径
        registry.addResourceHandler("/jiajiao/avatars/**")
                .addResourceLocations("file:" +appConfig.getAvatarPath() );
        registry.addResourceHandler("/jiajiao/images/**")
                .addResourceLocations("file:" +appConfig.getImagePath());


    }
}