package com.example.eureka.consumer.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(value = "eureka-provider")
public interface ProviderService {
    
    @GetMapping("/provider/port")
    String getPort();
    
    @GetMapping("/provider/info")
    String getInfo();
}
