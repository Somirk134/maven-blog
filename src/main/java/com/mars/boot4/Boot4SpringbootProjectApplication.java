package com.mars.boot4;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.mars.boot4.mapper")
public class Boot4SpringbootProjectApplication {

    static void main(String[] args) {

        SpringApplication.run(Boot4SpringbootProjectApplication.class, args);
    }

}
