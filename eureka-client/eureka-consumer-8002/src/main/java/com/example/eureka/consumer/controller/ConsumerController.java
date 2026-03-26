package com.example.eureka.consumer.controller;

import com.example.eureka.consumer.service.ProviderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
public class ConsumerController {

    @Autowired
    private RestTemplate restTemplate;
    
    @Autowired
    private ProviderService providerService;
    
    @Autowired
    private DiscoveryClient discoveryClient;

    @GetMapping("/consumer/info")
    public String info() {
        return restTemplate.getForObject("http://eureka-provider/provider/info", String.class);
    }

    @GetMapping("/consumer/port")
    public String port() {
        return restTemplate.getForObject("http://eureka-provider/provider/port", String.class);
    }
    
    // Feign 方式调用
    @GetMapping("/consumer/feign/port")
    public String feignPort() {
        return providerService.getPort();
    }
    
    @GetMapping("/consumer/feign/info")
    public String feignInfo() {
        return providerService.getInfo();
    }
    
    // 新增：查看可用的服务提供者实例列表
    @GetMapping("/consumer/providers")
    public List<ServiceInstance> getProviders() {
        return discoveryClient.getInstances("eureka-provider");
    }
}
