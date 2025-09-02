package com.emplois_2af.emplois.application.mappers;

import com.emplois_2af.emplois.application.dtos.JobDto;
import com.emplois_2af.emplois.domain.Job;
import org.mapstruct.Mapper;


@Mapper
public interface JobMapper extends IMapper<Job, JobDto> {
}
