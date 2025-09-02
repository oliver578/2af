package com.emplois_2af.emplois.application.mappers;

import com.emplois_2af.emplois.application.dtos.ExperienceDto;
import com.emplois_2af.emplois.domain.Experience;
import org.mapstruct.Mapper;

@Mapper
public interface ExperienceMapper extends IMapper<Experience, ExperienceDto> {
}
