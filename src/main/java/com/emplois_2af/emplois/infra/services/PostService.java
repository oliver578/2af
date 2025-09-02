package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.PostDto;
import com.emplois_2af.emplois.application.mappers.PostMapper;
import com.emplois_2af.emplois.application.services.IPostService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.Post;
import com.emplois_2af.emplois.infra.repositories.IPostRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Data
@Service
public class PostService implements IPostService {

    @Autowired
    private IPostRepository postRepository;

    @Autowired
    private PostMapper postMapper;

    @Override
    public PostDto create(PostDto postDto) {
        Post post = Post.builder()
                .createdAt(Instant.now())
                .createdBy(postDto.getCreatedBy())
                .build();
        return postMapper.toDto(postRepository.save(post));
    }

    @Override
    public PostDto findById(Long id) {
        return postMapper.toDto(postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Post not found with id: " + id)));
    }

    @Override
    public List<PostDto> findAll() {
        return postRepository.findAll().stream().map(postMapper::toDto).toList();
    }

    @Override
    public Page<PostDto> search(CustomPageRequest pageRequest) {

        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return postRepository.findAll(pageable).map(postMapper::toDto);
    }

    @Override
    public PostDto update(PostDto postDto) {
        Post post = postRepository.findById(postDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Post not found with id: " + postDto.getId()));
        post.setUpdatedBy("admin");
        post.setUpdatedAt(Instant.now());

        return postMapper.toDto(postRepository.save(post));
    }

    @Override
    public boolean delete(Long id) {
        postRepository.deleteById(id);
        return true;
    }

    @Override
    public List<PostDto> findByUserId(Long userId) {
        return null;
    }
}