package com.ebusi;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.ebusi.mapper")
public class EBusiApplication {
    public static void main(String[] args) {
        SpringApplication.run(EBusiApplication.class, args);
    }
}

