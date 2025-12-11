package com.example.Consumer_API.config;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "PRODUCER-API") //this name is taken from Service Discovery (Eureka)
public interface FeignClientConfig {

    @GetMapping("/producer")
    public String getProducerText();
}
