package com.example.first.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class dummy {

    @RequestMapping("/")
    public String greet() {
        return "Hello, World!";
    }

    @RequestMapping("/info")
    public String info() {
        return "This is a simple Spring Boot application.";
    }
}
