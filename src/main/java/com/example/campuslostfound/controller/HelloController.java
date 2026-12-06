package com.example.campuslostfound.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController  // 告诉 Spring Boot：这是一个处理 HTTP 请求的控制器
public class HelloController {

    @GetMapping("/hello") // 用户访问 /hello 时，执行下面的方法
    public String hello() {
        return "欢迎来到校园失物招领管理系统！";
    }
}
