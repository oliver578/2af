package com.emplois_2af.emplois.application.mappers.ref;

import com.emplois_2af.emplois.application.dtos.ref.ProfessionDto;
import com.emplois_2af.emplois.application.mappers.IMapper;
import com.emplois_2af.emplois.domain.ref.Profession;
import org.mapstruct.Mapper;

@Mapper
public interface ProfessionMapper extends IMapper<Profession, ProfessionDto> {

}
