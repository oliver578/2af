package com.emplois_2af.emplois.application.services;

import com.emplois_2af.emplois.application.dtos.InterviewDto;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IInterviewService extends IService<InterviewDto> {


    List<InterviewDto> findByApplicationId(Long applicationId);

    Page<InterviewDto> findByApplicationId(Long jobId, CustomPageRequest pageRequest);
}
