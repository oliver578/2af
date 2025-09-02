package com.emplois_2af.emplois.application.mappers.ref;

import com.emplois_2af.emplois.application.dtos.ref.LocationDto;
import com.emplois_2af.emplois.application.mappers.IMapper;
import com.emplois_2af.emplois.domain.ref.Location;
import org.mapstruct.Mapper;

@Mapper
public interface LocationMapper extends IMapper<Location, LocationDto> {


}
