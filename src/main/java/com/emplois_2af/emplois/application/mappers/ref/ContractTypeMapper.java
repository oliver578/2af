package com.emplois_2af.emplois.application.mappers.ref;

import com.emplois_2af.emplois.application.dtos.ref.ContractTypeDto;
import com.emplois_2af.emplois.application.mappers.IMapper;
import com.emplois_2af.emplois.domain.ref.ContractType;
import org.mapstruct.Mapper;

@Mapper
public interface ContractTypeMapper extends IMapper<ContractType, ContractTypeDto> {
}
