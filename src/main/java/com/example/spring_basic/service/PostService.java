package com.example.spring_basic.service;

import com.example.spring_basic.data.*;
import com.example.spring_basic.exception.PostNotFoundException;
import com.example.spring_basic.mapper.PostMapper;
import com.example.spring_basic.repository.PostRepository;
import com.example.spring_basic.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.access.AccessDeniedException;
import java.util.List;

@Service
public class PostService {
    private final PostRepository postRepository;
    private final PostMapper postMapper;
    private final UserRepository userRepository;

    public PostService(PostRepository postRepository, PostMapper postMapper, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.postMapper = postMapper;
        this.userRepository = userRepository;
    }

    public PostResponse getPost(Long id) {
        Post post = postRepository
                .findById(id)
                .orElseThrow(() ->
                        new PostNotFoundException(
                                "Post not found with id: " + id
                        )
                );

        return postMapper.toResponse(post);
    }

    public List<PostResponse> getUserPost() {
        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new UsernameNotFoundException("User is not authenticated");
        }

        String username  = authentication.getName();

        User user = userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found")
                );

        return postRepository
                .findByUser(user)
                .stream()
                .map(postMapper::toResponse)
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
        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new UsernameNotFoundException("User is not authenticated");
        }

        String username  = authentication.getName();

        User user = userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found")
                );

        Post post = new Post(
                user,
                request.getTitle(),
                request.getBody()
        );

        return postMapper.toResponse(postRepository.save(post));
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

        return postMapper.toResponse(postRepository.save(post));
    }

    public void deletePost(Long id) {
        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new UsernameNotFoundException("User is not authenticated");
        }

        String username = authentication.getName();

        User user = userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found")
                );

        Post post = postRepository
                .findById(id)
                .orElseThrow(() ->
                        new PostNotFoundException(
                                "Post not found with id: " + id
                        )
                );

        if (!post.getUser().getId().equals(user.getId())) {
            throw new AccessDeniedException(
                    "You are not allowed to delete this post"
            );
        }

        postRepository.delete(post);
    }
}
