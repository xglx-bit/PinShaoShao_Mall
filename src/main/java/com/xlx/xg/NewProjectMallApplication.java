package com.xlx.xg;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan({"com.xlx.xg.user.mapper", "com.xlx.xg.products.mapper"})
public class NewProjectMallApplication {

    public static void main(String[] args) {
        SpringApplication.run(NewProjectMallApplication.class, args);
    }

}
