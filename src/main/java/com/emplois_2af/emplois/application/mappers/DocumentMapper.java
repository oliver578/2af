package com.emplois_2af.emplois.application.mappers;

import com.emplois_2af.emplois.application.dtos.DocumentDto;
import com.emplois_2af.emplois.domain.Document;
import org.mapstruct.Mapper;

@Mapper
public interface DocumentMapper extends IMapper<Document, DocumentDto> {
}
