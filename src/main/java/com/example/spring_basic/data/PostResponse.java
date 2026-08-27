package com.example.spring_basic.data;

public record PostResponse(
        Long id,
        Long userId,
        String title,
        String body
) {
}
