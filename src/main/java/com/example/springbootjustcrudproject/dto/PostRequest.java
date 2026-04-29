package com.example.springbootjustcrudproject.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostRequest {
    @NotBlank(message = "Title bo'sh bo'lmasligi kerak")
    @Size(min = 3, max = 100, message = "Title 3 dan 100 gacha belgi bo'lishi kerak")
    private String title;
    @NotBlank(message = "Content bo'sh bo'lmasligi kerak")
    @Size(min = 10, message = "Content kamida 10 belgi bo'lishi kerak")
    private String content;
}
