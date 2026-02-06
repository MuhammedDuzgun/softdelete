package com.egitim.softdelete.mapper;

import com.egitim.softdelete.dto.CreatePostRequest;
import com.egitim.softdelete.dto.PostResponse;
import com.egitim.softdelete.entity.Post;
import org.springframework.stereotype.Component;

@Component
public class PostMapper {

    public Post mapToPost(CreatePostRequest request) {
        Post post = new Post();
        post.setTitle(request.title());
        post.setContent(request.content());
        return post;
    }

    public PostResponse mapToPostResponse(Post post) {
        PostResponse response = new PostResponse(
                post.getId(),
                post.getTitle(),
                post.getContent()
        );
        return response;
    };

}
