package com.emplois_2af.emplois.application.services;


import com.emplois_2af.emplois.application.dtos.JobDto;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IJobService extends IService<JobDto> {

    JobDto updateActivate(Long id);

    JobDto updateDeactivate(Long id);

    List<JobDto> findByValidatedAndActivated();

    Page<JobDto> findByValidatedAndActivated(CustomPageRequest pageRequest);

    JobDto updateValidate(Long id);

    JobDto updateInvalidate(Long id);

    List<JobDto> findByContractTypeId(Long contractTypeId);

    Page<JobDto> findByContractTypeId(Long contractTypeId, CustomPageRequest pageRequest);

    List<JobDto> findByDocumentId(Long documentId);

    Page<JobDto> findByDocumentId(Long documentId, CustomPageRequest pageRequest);

    List<JobDto> findByLevelId(Long levelId);

    Page<JobDto> findByLevelId(Long levelId, CustomPageRequest pageRequest);

    List<JobDto> findByCompanyId(Long companyId);

    Page<JobDto> findByCompanyId(Long companyId, CustomPageRequest pageRequest);

    List<JobDto> findBySectorId(Long sectorId);

    Page<JobDto> findBySectorId(Long sectorId, CustomPageRequest pageRequest);

    List<JobDto> findBySectorIdAndActivatedAndValidated(Long sectorId);

    Page<JobDto> findBySectorIdAndActivatedAndValidated(Long sectorId, CustomPageRequest pageRequest);

    List<JobDto> findByValidated(boolean validated);

    Page<JobDto> findByValidated(boolean validated, CustomPageRequest pageRequest);

    List<JobDto> findByActivated(boolean activated);

    Page<JobDto> findByActivated(boolean activated, CustomPageRequest pageRequest);

    List<JobDto> findByCompanyIdAndActivated(Long companyId, boolean activated);

    Page<JobDto> findByCompanyIdAndActivated(Long companyId, boolean activated, CustomPageRequest pageRequest);

    List<JobDto> findByCompanyIdAndValidated(Long companyId, boolean validated);

    Page<JobDto> findByCompanyIdAndValidated(Long companyId, boolean validated, CustomPageRequest pageRequest);

    List<JobDto> findByCompanyIdAndValidatedAndActivated(Long companyId, boolean validated, boolean activated);

    Page<JobDto> findByCompanyIdAndValidateAndActivated(Long companyId, boolean validated, boolean activated, CustomPageRequest pageRequest);

    Page<JobDto> filter(Long sectorId, Long availabilityId, Long salaryId, CustomPageRequest pageRequest);

    List<JobDto> findExpiredByCompanyId(Long id);

    Page<JobDto> findExpiredByCompanyId(Long id, CustomPageRequest pageRequest);
}
