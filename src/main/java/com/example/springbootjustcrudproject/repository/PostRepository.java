package com.example.springbootjustcrudproject.repository;

import com.example.springbootjustcrudproject.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {

}