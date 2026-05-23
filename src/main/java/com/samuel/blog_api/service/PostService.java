package com.samuel.blog_api.service;

import com.samuel.blog_api.dto.PostRequest;
import com.samuel.blog_api.dto.PostResponse;
import com.samuel.blog_api.entity.Post;
import com.samuel.blog_api.entity.User;
import com.samuel.blog_api.repository.PostRepository;
import com.samuel.blog_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostResponse create(PostRequest request) {
        String username = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        User author = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Post post = new Post();
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setSummary(request.getSummary());
        post.setAuthor(author);

        return toResponse(postRepository.save(post));
    }

    public List<PostResponse> getAll() {
        return postRepository.findAll()
                .stream().map(this::toResponse)
                .collect(Collectors.toList());
    }

    public PostResponse getById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post no encontrado"));
        return toResponse(post);
    }

    public PostResponse update(Long id, PostRequest request) {
        String username = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post no encontrado"));

        if (!post.getAuthor().getUsername().equals(username)) {
            throw new RuntimeException("No tienes permiso para editar este post");
        }

        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setSummary(request.getSummary());
        post.setUpdatedAt(LocalDateTime.now());

        return toResponse(postRepository.save(post));
    }

    public void delete(Long id) {
        String username = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post no encontrado"));

        if (!post.getAuthor().getUsername().equals(username)) {
            throw new RuntimeException("No tienes permiso para eliminar este post");
        }

        postRepository.delete(post);
    }

    private PostResponse toResponse(Post post) {
        PostResponse response = new PostResponse();
        response.setId(post.getId());
        response.setTitle(post.getTitle());
        response.setContent(post.getContent());
        response.setSummary(post.getSummary());
        response.setAuthorUsername(post.getAuthor().getUsername());
        response.setCreatedAt(post.getCreatedAt());
        response.setUpdatedAt(post.getUpdatedAt());
        return response;
    }
}