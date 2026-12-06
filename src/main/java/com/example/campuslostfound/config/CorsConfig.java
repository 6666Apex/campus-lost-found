
package com.example.campuslostfound.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {

        registry.addMapping("/**")
                // 允许前端开发服务器访问
                .allowedOrigins("http://localhost:5173")

                // 允许的请求方式
                .allowedMethods(
                        "GET",
                        "POST",
                        "PUT",
                        "DELETE",
                        "OPTIONS"
                )

                // 允许携带的请求头
                .allowedHeaders(
                        "Authorization",
                        "Content-Type"
                )

                // 当前不使用跨域 Cookie
                .allowCredentials(false)

                // 预检请求结果缓存时间
                .maxAge(3600);
    }
}
