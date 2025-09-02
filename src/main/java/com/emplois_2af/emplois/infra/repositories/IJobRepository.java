package com.emplois_2af.emplois.infra.repositories;


import com.emplois_2af.emplois.application.dtos.JobDto;
import com.emplois_2af.emplois.domain.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;


@Repository
public interface IJobRepository extends JpaRepository<Job, Long>, JpaSpecificationExecutor<Job> {
    List<Job> findBySectorId(Long sectorId);

    Page<Job> findBySectorId(Long sectorId, Pageable pageable);

    List<Job> findBySectorIdAndActivatedTrueAndValidatedTrue(Long sectorId);

    Page<Job> findBySectorIdAndActivatedTrueAndValidatedTrue(Long sectorId, Pageable pageable);

    List<Job> findByLevelId(Long levelId);

    Page<Job> findByLevelId(Long levelId, Pageable pageable);

    List<Job> findByContractTypeId(Long contractTypeId);

    Page<Job> findByContractTypeId(Long contractTypeId, Pageable pageable);

    List<Job> findByCompanyId(Long companyId);

    Page<Job> findByCompanyId(Long companyId, Pageable pageable);

    List<Job> findByDocumentId(Long documentId);

    Page<Job> findByDocumentId(Long documentId, Pageable pageable);

    List<Job> findByValidated(boolean validated);

    Page<Job> findByValidated(boolean validated, Pageable pageable);

    List<Job> findByActivated(boolean activated);

    Page<Job> findByActivated(boolean activated, Pageable pageable);

    List<Job> findByCompanyIdAndActivated(Long companyId, boolean activated);

    Page<Job> findByCompanyIdAndActivated(Long companyId, boolean activated, Pageable pageable);

    List<Job> findByCompanyIdAndValidated(Long companyId, boolean validated);

    Page<Job> findByCompanyIdAndValidated(Long companyId, boolean validated, Pageable pageable);

    List<Job> findByCompanyIdAndValidatedAndActivated(Long companyId, boolean validated, boolean activated);

    Page<Job> findByCompanyIdAndValidatedAndActivated(Long companyId, boolean validated, boolean activated, Pageable pageable);

    @Query("SELECT j FROM Job j WHERE j.limitDate < CURRENT_DATE AND j.company.id = :id")
    List<Job> findExpiredByCompanyId(Long id);

    @Query("SELECT j FROM Job j WHERE j.limitDate < CURRENT_DATE AND j.company.id = :id")
    Page<Job> findExpiredByCompanyId(Long id, Pageable pageable);

    List<Job> findByValidatedAndActivated(boolean validated, boolean activated);
    Page<Job> findByValidatedAndActivated(boolean validated, boolean activated, Pageable pageable);

}
