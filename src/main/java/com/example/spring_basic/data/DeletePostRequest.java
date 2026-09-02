package com.example.spring_basic.data;

public record DeletePostRequest(
        String title,
        String body
) { }
