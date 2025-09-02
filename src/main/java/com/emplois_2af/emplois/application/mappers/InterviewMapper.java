package com.emplois_2af.emplois.application.mappers;

import com.emplois_2af.emplois.application.dtos.InterviewDto;
import com.emplois_2af.emplois.domain.Interview;
import org.mapstruct.Mapper;

@Mapper
public interface InterviewMapper extends IMapper<Interview, InterviewDto> {

}
