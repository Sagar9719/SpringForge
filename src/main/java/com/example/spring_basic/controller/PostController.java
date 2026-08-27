package com.example.spring_basic.controller;

import com.example.spring_basic.data.*;
import com.example.spring_basic.service.PostService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/{id}")
    public PostResponse getPost(@PathVariable Long id) {
        return postService.getPost(id);
    }

    @GetMapping
    public List<PostResponse> getUserPost(@RequestParam Long userId) {
        return postService.getUserPost(userId);
    }

    @GetMapping("/{id}/title")
    public String getPostTitle(@PathVariable Long id) {
        return postService.getPostTitle(id);
    }

    @PostMapping
    public PostResponse createPost(@Valid @RequestBody CreatePostRequest request) {
        return postService.createPost(request);
    }

    @PutMapping("/{id}")
    public PostResponse updatePost(
            @PathVariable Long id,
            @Valid @RequestBody UpdatePostRequest request
    ) {
        return postService.updatePost(id, request);
    }

    @DeleteMapping("/{id}")
    public String deletePost(
            @PathVariable Long id
    ) {
        return postService.deletePost(id);
    }

    @DeleteMapping
    public String deletePost(
            @Valid @RequestBody DeletePostRequest request
    ) {
        return postService.deletePostEntity(request);
    }
}
