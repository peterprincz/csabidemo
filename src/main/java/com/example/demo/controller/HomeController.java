package com.example.demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    private static final Logger log = LoggerFactory.getLogger(HomeController.class);


    @GetMapping("/")
    public String home(HttpServletRequest request) {
        String ip = request.getRemoteAddr();
        log.info("Request came from ip:" + ip);
        return "Hello: " + ip;
    }
}