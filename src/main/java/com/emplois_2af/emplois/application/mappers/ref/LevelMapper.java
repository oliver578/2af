package com.emplois_2af.emplois.application.mappers.ref;

import com.emplois_2af.emplois.application.dtos.ref.LevelDto;
import com.emplois_2af.emplois.application.mappers.IMapper;
import com.emplois_2af.emplois.domain.ref.Level;
import org.mapstruct.Mapper;

@Mapper
public interface LevelMapper extends IMapper<Level, LevelDto> {

}
