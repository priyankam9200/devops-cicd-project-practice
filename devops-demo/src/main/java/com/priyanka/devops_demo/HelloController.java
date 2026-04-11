package com.priyanka.devosdemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "Hello from Priyanka's DevOps Project! CI/CD Pipeline is working!";
    }

    @GetMapping("/health")
    public String health() {
        return "Application is healthy!";
    }
}