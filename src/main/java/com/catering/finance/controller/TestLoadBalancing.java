package com.catering.finance.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test/load-balancing")
public class TestLoadBalancing {

    @Value("${server.port}")
    private String port;

    @GetMapping
    public String test() {
        try {
            Thread.sleep(50); //artificial latency
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "Response from port: " + port;
    }
}