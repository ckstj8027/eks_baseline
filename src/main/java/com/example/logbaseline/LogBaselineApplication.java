package com.example.logbaseline;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class LogBaselineApplication {

    public static void main(String[] args) {
        SpringApplication.run(LogBaselineApplication.class, args);
    }

}
