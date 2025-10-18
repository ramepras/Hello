package com.hello.app.service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {
    public String welcome() {
        return "Welcome to HelloService";
    }
    public String version() {
        return "version v1";
    }
    public String home() {
        return "Home";
    }
}
