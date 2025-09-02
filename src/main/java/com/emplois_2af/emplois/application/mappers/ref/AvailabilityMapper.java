package com.emplois_2af.emplois.application.mappers.ref;

import com.emplois_2af.emplois.application.dtos.ref.AvailabilityDto;
import com.emplois_2af.emplois.application.mappers.IMapper;
import com.emplois_2af.emplois.domain.ref.Availability;
import org.mapstruct.Mapper;

@Mapper
public interface AvailabilityMapper extends IMapper<Availability, AvailabilityDto> {

}
