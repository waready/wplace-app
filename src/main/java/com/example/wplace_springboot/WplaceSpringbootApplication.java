package com.example.wplace_springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example.wplace_springboot")
public class WplaceSpringbootApplication {
    public static void main(String[] args) {
        SpringApplication.run(WplaceSpringbootApplication.class, args);
    }
}
