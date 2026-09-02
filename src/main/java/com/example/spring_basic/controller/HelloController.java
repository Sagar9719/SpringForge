package com.example.spring_basic.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class HelloController {

    @GetMapping("/hello")
    String hello() {
        return "Hello AI";
    }

    @GetMapping("/about")
    String about() {
        return "Day 1 Of AI";
    }
}
