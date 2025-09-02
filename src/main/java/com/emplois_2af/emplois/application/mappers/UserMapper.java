package com.emplois_2af.emplois.application.mappers;

import com.emplois_2af.emplois.application.dtos.UserDto;
import com.emplois_2af.emplois.domain.User;
import org.mapstruct.Mapper;


@Mapper
public interface UserMapper extends IMapper<User, UserDto> {
}
