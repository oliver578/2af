package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.PostDto;
import com.emplois_2af.emplois.application.services.IPostService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
@Data
public class PostController {

    @Autowired
    private IPostService postService;

    @GetMapping("/hello")
    private String sayHello() {
        return "Hello world";
    }

    @PostMapping
    public PostDto create() {
        PostDto postDto = PostDto.builder()
                .build();
        return postService.create(postDto);
    }

    @GetMapping("/{id}/show")
    public PostDto findById(@PathVariable Long id) {
        return postService.findById(id);
    }

    @GetMapping
    public List<PostDto> findAll() {
        return postService.findAll();
    }

    @GetMapping("/search")
    public Page<PostDto> search(CustomPageRequest pageRequest) {
        return postService.search(pageRequest);
    }

    @PutMapping("/{id}")
    public PostDto update(@PathVariable Long id) {
        PostDto postDto = PostDto.builder().build();
        // Set the necessary fields for postDto here if needed
        return postService.update(postDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return postService.delete(id);
    }
}
