package com.baiwang.usercrud;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 启动类
 *
 * @author Summer
 * @date 2026-07-12
 */
@SpringBootApplication
@MapperScan("com.baiwang.usercrud.mapper")
public class UserCrudDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserCrudDemoApplication.class, args);
    }
}
