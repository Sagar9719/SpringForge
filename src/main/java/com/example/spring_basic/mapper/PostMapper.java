package com.example.spring_basic.mapper;

import com.example.spring_basic.data.Post;
import com.example.spring_basic.data.PostResponse;
import org.springframework.stereotype.Component;

@Component
public class PostMapper {
    public PostResponse toResponse(Post post) {
        return new PostResponse(
                post.getId(),
                post.getUserId(),
                post.getTitle(),
                post.getBody()
        );
    }
}
