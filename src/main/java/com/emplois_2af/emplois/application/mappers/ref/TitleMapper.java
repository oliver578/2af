package com.emplois_2af.emplois.application.mappers.ref;

import com.emplois_2af.emplois.application.dtos.ref.TitleDto;
import com.emplois_2af.emplois.application.mappers.IMapper;
import com.emplois_2af.emplois.domain.ref.Title;
import org.mapstruct.Mapper;

@Mapper
public interface TitleMapper extends IMapper<Title, TitleDto> {
}
