package com.emplois_2af.emplois.application.services;

import com.emplois_2af.emplois.application.dtos.DiplomaDto;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IDiplomaService extends IService<DiplomaDto> {
    List<DiplomaDto> findByCandidateId(Long candidateId);

    Page<DiplomaDto> findByCandidateId(Long candidateId, CustomPageRequest pageRequest);
}
