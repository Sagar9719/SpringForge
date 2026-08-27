package com.example.spring_basic.service;

import com.example.spring_basic.data.*;
import com.example.spring_basic.exception.PostNotFoundException;
import com.example.spring_basic.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {
    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public PostResponse getPost(Long id) {
        Post post = postRepository
                .findById(id)
                .orElseThrow(() ->
                        new PostNotFoundException(
                                "Post not found with id: " + id
                        )
                );

        return new PostResponse(
                post.getId(),
                post.getUserId(),
                post.getTitle(),
                post.getBody()
        );
    }

    public List<PostResponse> getUserPost(Long userId) {
        return postRepository
                .findByUserId(userId)
                .stream()
                .map(post -> new PostResponse(
                        post.getId(),
                        post.getUserId(),
                        post.getTitle(),
                        post.getBody()
                ))
                .toList();
    }

    public String getPostTitle(Long id) {
        Post post = postRepository
                .findById(id)
                .orElseThrow(() ->
                        new PostNotFoundException(
                                "Post not found with id: " + id
                        )
                );

        return post.getTitle();
    }

    public PostResponse createPost(CreatePostRequest request) {
        Post post = new Post(
                request.getUserId(),
                request.getTitle(),
                request.getBody()
        );

        post = postRepository.save(post);

        return new PostResponse(
                post.getId(),
                post.getUserId(),
                post.getTitle(),
                post.getBody()
        );
    }

    public PostResponse updatePost(Long id, UpdatePostRequest request) {
        Post post = postRepository
                .findById(id)
                .orElseThrow(() ->
                        new PostNotFoundException(
                                "Post not found with id: " + id
                        )
                );
        post.setTitle(request.title());
        post.setBody(request.body());

        post = postRepository.save(post);

        return new PostResponse(
                post.getId(),
                post.getUserId(),
                post.getTitle(),
                post.getBody()
        );
    }

    public String deletePost(Long id) {
        Post post = postRepository
                .findById(id)
                .orElseThrow(() ->
                        new PostNotFoundException(
                                "Post not found with id: " + id
                        )
                );

        postRepository.delete(post);

        return "Post deleted successfully with id: " + id;
    }

    public String deletePostEntity(DeletePostRequest request) {
        Post post = postRepository
                .findByUserIdAndTitleAndBody(
                        request.userId(),
                        request.title(),
                        request.body()
                )
                .orElseThrow(() ->
                                new PostNotFoundException(
                                        "Post not found"
                                )
                        );

        postRepository.delete(post);

        return "Post deleted successfully";
    }
}
