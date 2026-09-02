package com.example.spring_basic.repository;

import com.example.spring_basic.data.Post;
import com.example.spring_basic.data.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByUser(User user);

    Optional<Post> findByUserIdAndTitleAndBody(
            Long userid,
            String title,
            String body
    );

    List<Post> findByTitle(String title);

//    List<Post> findByUserIdAndTitle(
//            Long userId,
//            String title
//    );
//
//    List<Post> findByUserIdOrTitle(
//            Long UserId,
//            String title
//    );
//
//    @Query("""
//                SELECT p
//                FROM Post p
//                WHERE p.userId = :userId
//                  AND LOWER(p.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
//            """)
//    List<Post> searchPosts(
//            @Param("userId") Long userId,
//            @Param("keyword") String keyword
//    ); // equivalent to findByUserIdAndTitleContainingIgnoreCaseAndBodyContaining
}
