package com.emplois_2af.emplois.application.services;


import com.emplois_2af.emplois.application.dtos.NotificationDto;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import org.springframework.data.domain.Page;

public interface INotificationService extends IService<NotificationDto> {

    Page<NotificationDto> findByUserId(Long userId, CustomPageRequest pageRequest);
}
