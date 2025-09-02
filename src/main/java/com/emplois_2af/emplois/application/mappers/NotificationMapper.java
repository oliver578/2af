package com.emplois_2af.emplois.application.mappers;

import com.emplois_2af.emplois.application.dtos.NotificationDto;
import com.emplois_2af.emplois.domain.Notification;
import org.mapstruct.Mapper;

@Mapper
public interface NotificationMapper extends IMapper<Notification, NotificationDto> {

}
