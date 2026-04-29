package com.example.springbootjustcrudproject.controller;


import com.example.springbootjustcrudproject.dto.PostRequest;
import com.example.springbootjustcrudproject.dto.PostResponse;
import com.example.springbootjustcrudproject.entity.Post;
import com.example.springbootjustcrudproject.repository.PostRepository;
import com.example.springbootjustcrudproject.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

    public final PostService postService;
    private final PostRepository postRepository;

    @GetMapping
    public Page<PostResponse> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return postService.getAll(page, size);
    }


    @GetMapping("/{id}")
    public PostResponse getById(@PathVariable Long id){
        return postService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PostResponse create(@Valid @RequestBody PostRequest postRequest, @AuthenticationPrincipal UserDetails userDetails){
        return postService.create(postRequest,userDetails.getUsername());
    }

    @PutMapping("/{id}")
    public PostResponse update(@PathVariable Long id , @Valid @RequestBody PostRequest postRequest,@AuthenticationPrincipal UserDetails userDetails){
        return postService.update(id,postRequest,userDetails.getUsername());
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id,@AuthenticationPrincipal UserDetails userDetails){
        postService.deleteById(id,userDetails.getUsername());
    }




}
