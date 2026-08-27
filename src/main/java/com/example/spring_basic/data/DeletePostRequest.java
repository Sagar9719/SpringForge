package com.example.spring_basic.data;

public record DeletePostRequest(
        Long userId,
        String title,
        String body
) { }
