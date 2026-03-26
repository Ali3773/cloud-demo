package com.example.eureka.provider.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProviderController {

    @Value("${server.port}")
    private String port;

    @Autowired
    private DiscoveryClient discoveryClient;

    @GetMapping("/provider/info")
    public String info() {
        return "服务提供者：" + port;
    }

    @GetMapping("/provider/port")
    public String port() {
        return "当前端口：" + port;
    }

    @GetMapping("/provider/discovery")
    public List<ServiceInstance> discovery() {
        return discoveryClient.getInstances("eureka-provider");
    }
}
