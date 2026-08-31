package com.example.spring_basic.controller;

import com.example.spring_basic.data.*;
import com.example.spring_basic.service.PostService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<PostResponse> getPost(@PathVariable Long id) {
        return ResponseEntity.ok(
                postService.getPost(id)
        );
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
    public ResponseEntity<PostResponse> createPost(@Valid @RequestBody CreatePostRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(postService.createPost(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostResponse> updatePost(
            @PathVariable Long id,
            @Valid @RequestBody UpdatePostRequest request
    ) {
        return ResponseEntity.ok(
                postService.updatePost(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(
            @PathVariable Long id
    ) {
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public String deletePost(
            @Valid @RequestBody DeletePostRequest request
    ) {
        return postService.deletePostEntity(request);
    }
}
