package com.emplois_2af.emplois.application.services;


import com.emplois_2af.emplois.application.dtos.MessageDto;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IMessageService extends IService<MessageDto> {
    List<MessageDto> findByUserId(Long userId);

    Page<MessageDto> findByUserId(Long userId, CustomPageRequest pageRequest);

}
