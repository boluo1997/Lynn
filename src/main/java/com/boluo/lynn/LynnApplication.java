package com.boluo.lynn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class LynnApplication {

    public static void main(String[] args) {
        SpringApplication.run(LynnApplication.class, args);
    }

}
