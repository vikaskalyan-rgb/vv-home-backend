package com.vv.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class VVApplication {
    public static void main(String[] args) {
        SpringApplication.run(VVApplication.class, args);
    }
}
