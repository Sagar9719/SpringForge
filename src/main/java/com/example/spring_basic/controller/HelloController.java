package com.example.spring_basic.controller;

import com.example.spring_basic.data.User;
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

    @GetMapping("/user")
    User user() {
        return new User(
                "Sagar Dehlan",
                "Spring AI"
        );
    }
}
