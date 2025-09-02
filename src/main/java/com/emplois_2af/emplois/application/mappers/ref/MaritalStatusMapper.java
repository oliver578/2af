package com.emplois_2af.emplois.application.mappers.ref;

import com.emplois_2af.emplois.application.dtos.ref.MaritalStatusDto;
import com.emplois_2af.emplois.application.mappers.IMapper;
import com.emplois_2af.emplois.domain.ref.MaritalStatus;
import org.mapstruct.Mapper;

@Mapper
public interface MaritalStatusMapper extends IMapper<MaritalStatus, MaritalStatusDto> {

}
