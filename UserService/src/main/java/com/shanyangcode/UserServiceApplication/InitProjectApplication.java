package com.shanyangcode.UserServiceApplication;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.shanyangcode.UserServiceApplication.mapper")
public class InitProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(InitProjectApplication.class, args);
    }

}
