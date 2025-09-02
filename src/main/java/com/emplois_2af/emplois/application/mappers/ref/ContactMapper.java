package com.emplois_2af.emplois.application.mappers.ref;

import com.emplois_2af.emplois.application.dtos.ref.ContactDto;
import com.emplois_2af.emplois.application.mappers.IMapper;
import com.emplois_2af.emplois.domain.ref.Contact;
import org.mapstruct.Mapper;

@Mapper
public interface ContactMapper extends IMapper<Contact, ContactDto> {

}
