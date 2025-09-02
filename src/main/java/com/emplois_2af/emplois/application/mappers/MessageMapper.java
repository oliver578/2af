package com.emplois_2af.emplois.application.mappers;

import com.emplois_2af.emplois.application.dtos.MessageDto;
import com.emplois_2af.emplois.domain.Message;
import org.mapstruct.Mapper;


@Mapper
public interface MessageMapper extends IMapper<Message, MessageDto> {
}
