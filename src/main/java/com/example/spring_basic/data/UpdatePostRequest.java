package com.example.spring_basic.data;

public record UpdatePostRequest(
        String title,
        String body
) {}
