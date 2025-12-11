package com.example.Consumer_API.controller;

import com.example.Consumer_API.config.FeignClientConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class ConsumerController {

    @Autowired
    private RestTemplate restTemplate;

    // This is using Rest Template.
    // The disadvantage is that we need to provide and hardcode the URL + port of the API we are calling.

    /*
    @GetMapping("/consumer")
    public String sendMessage(){
        String producerText = restTemplate.getForObject("http://localhost:8081/producer", String.class);
        return "Consumer received message: " + producerText;
    }
    */

    // This is using Feign Client.
    // One thing to remember is that we need Service Discovery to use Feign Client.
    // Major advantage of Feign Client: It automatically does Load Balancing using Ribbon.
    @Autowired
    private FeignClientConfig feignClient;

    @GetMapping("/consumer")
    public String sendMessage(){
        String producerText = feignClient.getProducerText();
        return "Consumer received message: " + producerText;
    }
}
