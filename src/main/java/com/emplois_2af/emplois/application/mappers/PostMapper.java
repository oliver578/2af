package com.emplois_2af.emplois.application.mappers;

import com.emplois_2af.emplois.application.dtos.PostDto;
import com.emplois_2af.emplois.domain.Post;
import org.mapstruct.Mapper;

@Mapper
public interface PostMapper extends IMapper<Post, PostDto> {
}
