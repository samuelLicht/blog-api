package com.samuel.blog_api.dto;

import lombok.Data;

@Data
public class PostRequest {
    private String title;
    private String content;
    private String summary;
}