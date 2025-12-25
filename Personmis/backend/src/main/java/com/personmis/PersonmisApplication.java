package com.personmis;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Personnel Management System Application
 */
@SpringBootApplication
@MapperScan("com.personmis.mapper")
public class PersonmisApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(PersonmisApplication.class, args);
    }
}

