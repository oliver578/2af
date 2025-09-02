package com.emplois_2af.emplois.application.mappers.ref;

import com.emplois_2af.emplois.application.dtos.ref.CountryDto;
import com.emplois_2af.emplois.application.mappers.IMapper;
import com.emplois_2af.emplois.domain.ref.Country;
import org.mapstruct.Mapper;

@Mapper
public interface CountryMapper extends IMapper<Country, CountryDto> {
}
