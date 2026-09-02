package com.example.spring_basic.data;

public record PostResponse(
        Long id,
        String title,
        String body
) {
}
