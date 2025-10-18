package com.hello.client.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class HelloClientService {
    @Autowired
    private RestTemplate restTemplate;

    private static final String BASE_URL = "http://localhost:7001/hello";

    public void home() {
        String url = BASE_URL;
        String response = restTemplate.getForObject(url, String.class);
        System.out.println(response);
    }
    public void version() {
        String url = BASE_URL+"/version";
        String response = restTemplate.getForObject(url, String.class);
        System.out.println(response);
    }
}
