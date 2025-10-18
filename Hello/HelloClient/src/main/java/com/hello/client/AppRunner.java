package com.hello.client;

import com.hello.client.service.HelloClientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AppRunner implements CommandLineRunner {
    @Autowired
    private final HelloClientService helloClientService;

    @Override
    public void run(String... args) throws Exception {
        log.info("Hello");
        helloClientService.home();
        helloClientService.version();
    }
}
