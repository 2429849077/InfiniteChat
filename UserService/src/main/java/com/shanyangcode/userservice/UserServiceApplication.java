package com.shanyangcode.userservice;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.shanyangcode.userservice.mapper")
@SpringBootApplication(scanBasePackages = {"com.shanyangcode.userservice", "com.shanyangcode.common"})
public class UserServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }

}