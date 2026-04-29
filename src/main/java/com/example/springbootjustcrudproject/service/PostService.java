package com.example.springbootjustcrudproject.service;


import com.example.springbootjustcrudproject.dto.PostRequest;
import com.example.springbootjustcrudproject.dto.PostResponse;
import com.example.springbootjustcrudproject.entity.Post;
import com.example.springbootjustcrudproject.entity.User;
import com.example.springbootjustcrudproject.exception.PostNotFoundException;
import com.example.springbootjustcrudproject.repository.PostRepository;
import com.example.springbootjustcrudproject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;


    public PostResponse create(PostRequest postRequest, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Username not found"));
        Post post = new Post();
        post.setTitle(postRequest.getTitle());
        post.setContent(postRequest.getContent());
        post.setAuthor(user);
        Post savedPost = postRepository.save(post);
        return toResponse(savedPost);
    }

    public Page<PostResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return postRepository.findAll(pageable)
                .map(this::toResponse);
    }

    public PostResponse getById(Long id){
    Post post = postRepository.findById(id).orElseThrow(()-> new PostNotFoundException(id));
    return toResponse(post);
    }

    public PostResponse update(Long id, PostRequest postRequest,String username) {
        Post post = postRepository.findById(id).orElseThrow(()-> new PostNotFoundException(id));
        if(!post.getAuthor().getUsername().equals(username)) {
            throw new RuntimeException("you can only update your posts");
        }
        post.setTitle(postRequest.getTitle());
        post.setContent(postRequest.getContent());
        postRepository.save(post);
        return toResponse(post);
    }

    public void deleteById(Long id,String username){
        Post existing = postRepository.findById(id)
                .orElseThrow(() -> new PostNotFoundException(id));
        if (!existing.getAuthor().getUsername().equals(username)) {
            throw new RuntimeException("You can only delete your own posts");
        }
        postRepository.deleteById(id);

    }

    public PostResponse toResponse(Post post){
        return new PostResponse(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getAuthor().getUsername());
    }

}
