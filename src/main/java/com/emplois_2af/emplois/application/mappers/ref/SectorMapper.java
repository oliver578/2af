package com.emplois_2af.emplois.application.mappers.ref;


import com.emplois_2af.emplois.application.dtos.ref.SectorDto;
import com.emplois_2af.emplois.application.mappers.IMapper;
import com.emplois_2af.emplois.domain.ref.Sector;
import org.mapstruct.Mapper;

@Mapper
public interface SectorMapper extends IMapper<Sector, SectorDto> {

}
