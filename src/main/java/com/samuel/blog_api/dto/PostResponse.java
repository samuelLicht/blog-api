package com.samuel.blog_api.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PostResponse {
    private Long id;
    private String title;
    private String content;
    private String summary;
    private String authorUsername;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}