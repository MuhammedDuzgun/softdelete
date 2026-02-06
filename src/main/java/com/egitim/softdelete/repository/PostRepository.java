package com.egitim.softdelete.repository;

import com.egitim.softdelete.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface PostRepository extends JpaRepository<Post, Long> {
    Optional<Post> findById(Long id);
    boolean existsByTitleAndContentAndDeletedFalse(String title, String content);

    @Query(value = "SELECT * FROM posts", nativeQuery = true)
    List<Post> getAllIncludingDeleted();

    @Query(value = "SELECT * FROM posts WHERE deleted = true", nativeQuery = true)
    List<Post> getAllOnlyDeleted();

}
