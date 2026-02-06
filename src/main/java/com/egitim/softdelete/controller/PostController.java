package com.egitim.softdelete.controller;

import com.egitim.softdelete.dto.CreatePostRequest;
import com.egitim.softdelete.dto.PostResponse;
import com.egitim.softdelete.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    //get all posts
    @GetMapping
    public ResponseEntity<List<PostResponse>> getAllPosts() {
        return ResponseEntity.ok(postService.getAllPosts());
    }

    //get all posts including deleted
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public ResponseEntity<List<PostResponse>> getAllPostsIncludingDeleted() {
        return ResponseEntity.ok(postService.getAllPostsIncludingDeleted());
    }

    //get all deleted posts
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/deleted")
    public ResponseEntity<List<PostResponse>> getAllDeletedPosts() {
        return ResponseEntity.ok(postService.getAllDeletedPosts());
    }

    //create post
    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public ResponseEntity<PostResponse> createPost(@RequestBody CreatePostRequest request) {
        return new ResponseEntity<>(postService.createPost(request), HttpStatus.CREATED);
    }

    //delete post
    @PreAuthorize("hasRole('USER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable("id") Long id) {
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }
}
