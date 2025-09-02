package com.emplois_2af.emplois.application.mappers;

import com.emplois_2af.emplois.application.dtos.ApplicationDto;
import com.emplois_2af.emplois.domain.Application;
import org.mapstruct.Mapper;

@Mapper
public interface ApplicationMapper extends IMapper<Application, ApplicationDto> {
}
