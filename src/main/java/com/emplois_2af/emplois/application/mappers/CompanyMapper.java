package com.emplois_2af.emplois.application.mappers;

import com.emplois_2af.emplois.application.dtos.CompanyDto;
import com.emplois_2af.emplois.domain.Company;
import org.mapstruct.Mapper;

@Mapper
public interface CompanyMapper extends IMapper<Company, CompanyDto> {
}
