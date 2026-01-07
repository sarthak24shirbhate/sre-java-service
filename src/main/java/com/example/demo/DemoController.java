package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/health")
    public String health() {
        return "Service is UP";
    }

    @GetMapping("/slow")
    public String slow() throws InterruptedException {
        Thread.sleep(5000); // simulate latency
        return "Slow response";
    }

    @GetMapping("/error")
    public String error() {
        return "Handled error gracefully";
    }
}


