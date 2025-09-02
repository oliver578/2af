package com.emplois_2af.emplois.application.mappers.ref;

import com.emplois_2af.emplois.application.dtos.ref.SkillsDto;
import com.emplois_2af.emplois.application.mappers.IMapper;
import com.emplois_2af.emplois.domain.ref.Skills;
import org.mapstruct.Mapper;

@Mapper
public interface SkillsMapper extends IMapper<Skills, SkillsDto> {
}
