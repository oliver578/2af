package com.emplois_2af.emplois.application.services;

import com.emplois_2af.emplois.application.dtos.ExperienceDto;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import org.springframework.data.domain.Page;

import java.util.List;


public interface IExperienceService extends IService<ExperienceDto> {
    List<ExperienceDto> findByCandidateId(Long candidateId);

    Page<ExperienceDto> findByCandidateId(Long candidateId, CustomPageRequest pageRequest);
}
