package com.klu.skill9;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class Skill9Application {

    public static void main(String[] args) {
        SpringApplication.run(Skill9Application.class, args);
    }

}