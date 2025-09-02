package com.emplois_2af.emplois.application.mappers;

import com.emplois_2af.emplois.application.dtos.DiplomaDto;
import com.emplois_2af.emplois.domain.Diploma;
import org.mapstruct.Mapper;

@Mapper
public interface DiplomaMapper extends IMapper<Diploma, DiplomaDto> {
}
