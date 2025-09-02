package com.emplois_2af.emplois.application.services;

import com.emplois_2af.emplois.application.dtos.ApplicationDto;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface IApplicationService extends IService<ApplicationDto> {

    ApplicationDto updateReject(ApplicationDto applicationDto);

    ApplicationDto updateShortList(ApplicationDto applicationDto);

    ApplicationDto updateInterviewed(ApplicationDto applicationDto);

    ApplicationDto updateAccept(ApplicationDto applicationDto);

    List<ApplicationDto> findByCandidateId(Long candidateId);

    Page<ApplicationDto> findByCandidateId(Long candidateId, CustomPageRequest pageRequest);

    List<ApplicationDto> findByJobId(Long candidateId);

    Page<ApplicationDto> findByJobId(Long candidateId, CustomPageRequest pageRequest);

    Page<ApplicationDto> findByCompanyId(Long candidateId, CustomPageRequest pageRequest);

    List<ApplicationDto> findByCompanyId(Long companyId);

    List<ApplicationDto> findByAccepted(boolean accepted);

    Page<ApplicationDto> findByAccepted(boolean accepted, CustomPageRequest pageRequest);

    List<ApplicationDto> findByInterviewed(boolean interviewed);

    Page<ApplicationDto> findByInterviewed(boolean interviewed, CustomPageRequest pageRequest);

    List<ApplicationDto> findByShortListed(boolean shortListed);

    Page<ApplicationDto> findByShortListed(boolean shortListed, CustomPageRequest pageRequest);

    List<ApplicationDto> findByRejected(boolean rejected);

    Page<ApplicationDto> findByRejected(boolean rejected, CustomPageRequest pageRequest);

    //////////////////////////////////////////////
    List<ApplicationDto> findByJobIdAndAccepted(Long jobId, boolean accepted);

    Page<ApplicationDto> findByJobIdAndAccepted(Long jobId, boolean accepted, CustomPageRequest pageRequest);

    List<ApplicationDto> findByJobIdAndInterviewed(Long jobId, boolean interviewed);

    Page<ApplicationDto> findByJobIdAndInterviewed(Long jobId, boolean interviewed, CustomPageRequest pageRequest);

    List<ApplicationDto> findByJobIdAndShortListed(Long jobId, boolean shortListed);

    Page<ApplicationDto> findByJobIdAndShortListed(Long jobId, boolean shortListed, CustomPageRequest pageRequest);

    List<ApplicationDto> findByJobIdAndRejected(Long jobId, boolean rejected);

    Page<ApplicationDto> findByJobIdAndRejected(Long jobId, boolean rejected, CustomPageRequest pageRequest);

    Optional<ApplicationDto> findByJobIdAndCandidateId(Long jobId, Long candidateId);
}
