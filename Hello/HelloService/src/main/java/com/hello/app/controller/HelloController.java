package com.hello.app.controller;

import com.hello.app.service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/hello")
public class HelloController {
    @Autowired
    private final HelloService helloService;
    private final AtomicLong counter = new AtomicLong();

    public HelloController(HelloService helloService) {
        this.helloService = helloService;
    }

    @GetMapping
    public String home() {
        return helloService.home();
    }

    @GetMapping("/")
    public String hello() {
        return helloService.welcome();
    }

    @GetMapping("/version")
    public String version() {
        return helloService.version();
    }
}
