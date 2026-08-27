package com.example.spring_basic.repository;

import com.example.spring_basic.data.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByUserId(Long userId);

    Optional<Post> findByUserIdAndTitleAndBody(
            Long userId,
            String title,
            String body
    );
}
