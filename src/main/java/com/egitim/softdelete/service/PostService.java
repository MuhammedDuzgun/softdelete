package com.egitim.softdelete.service;

import com.egitim.softdelete.dto.CreatePostRequest;
import com.egitim.softdelete.dto.PostResponse;
import com.egitim.softdelete.entity.Post;
import com.egitim.softdelete.exception.ResourceAlreadyExistsException;
import com.egitim.softdelete.exception.ResourceNotFoundException;
import com.egitim.softdelete.mapper.PostMapper;
import com.egitim.softdelete.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final PostMapper postMapper;

    public PostService(PostRepository postRepository, PostMapper postMapper) {
        this.postRepository = postRepository;
        this.postMapper = postMapper;
    }

    //get all posts
    public List<PostResponse> getAllPosts() {
        return postRepository.findAll()
                .stream()
                .map(postMapper::mapToPostResponse)
                .toList();
    }

    //get all posts including deleted
    public List<PostResponse> getAllPostsIncludingDeleted() {
        return postRepository.getAllIncludingDeleted()
                .stream()
                .map(postMapper::mapToPostResponse)
                .toList();
    }

    //get all deleted posts
    public List<PostResponse> getAllDeletedPosts() {
        return postRepository.getAllOnlyDeleted()
                .stream()
                .map(postMapper::mapToPostResponse)
                .toList();
    }

    //create post
    public PostResponse createPost(CreatePostRequest request) {
        //is post already exists
        if (postRepository.existsByTitleAndContentAndDeletedFalse(request.title(), request.content())) {
            throw new ResourceAlreadyExistsException("Post already exists");
        }

        return postMapper.mapToPostResponse(postRepository.save(postMapper.mapToPost(request)));
    }

    //delete post
    public void deletePost(Long id) {
        Post postToDelete = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + id));
        postRepository.delete(postToDelete);
    }
}
