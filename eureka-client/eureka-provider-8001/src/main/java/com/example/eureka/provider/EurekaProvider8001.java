package com.example.eureka.provider;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class EurekaProvider8001 {
    public static void main(String[] args) {
        SpringApplication.run(EurekaProvider8001.class, args);
    }
}
