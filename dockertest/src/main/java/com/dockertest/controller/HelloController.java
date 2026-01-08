package com.dockertest.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {


    @Value("${readvalue:Rihansh}")
    private String javaHome;

    @GetMapping
    public String getHello() {
        return "Hello " + javaHome;
    }
}
