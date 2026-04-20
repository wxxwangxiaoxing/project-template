package com.example.mybatis.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan(basePackages = "com.example.**.mapper")
public class MyBatisAutoConfiguration {
    // 可以在这里添加自定义的MyBatis配置
}