package com.emplois_2af.emplois.infra.repositories;


import com.emplois_2af.emplois.domain.Application;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByJobId(Long candidateId);

    Page<Application> findByJobId(Long candidateId, Pageable pageable);

    List<Application> findByCandidateId(Long candidateId);

    Page<Application> findByCandidateId(Long candidateId, Pageable pageable);

    @Query("SELECT a FROM Application a WHERE job.company.id = :companyId")
    List<Application> findByCompanyId(Long companyId);

    @Query("SELECT a FROM Application a WHERE job.company.id = :companyId")
    Page<Application> findByCompanyId(Long companyId, Pageable pageable);

    List<Application> findByAccepted(boolean accepted);

    Page<Application> findByAccepted(boolean accepted, Pageable pageable);

    List<Application> findByInterviewed(boolean interviewed);

    Page<Application> findByInterviewed(boolean interviewed, Pageable pageable);

    List<Application> findByShortListed(boolean shortListed);

    Page<Application> findByShortListed(boolean shortListed, Pageable pageable);

    List<Application> findByRejected(boolean rejected);

    Page<Application> findByRejected(boolean shortlisted, Pageable pageable);

    List<Application> findByJobIdAndAccepted(Long jobId, boolean accepted);

    Page<Application> findByJobIdAndAccepted(Long jobId, boolean accepted, Pageable pageable);

    List<Application> findByJobIdAndInterviewed(Long jobId, boolean interviewed);

    Page<Application> findByJobIdAndInterviewed(Long jobId, boolean interviewed, Pageable pageable);

    List<Application> findByJobIdAndShortListed(Long jobId, boolean shortListed);

    Page<Application> findByJobIdAndShortListed(Long jobId, boolean shortListed, Pageable pageable);

    List<Application> findByJobIdAndRejected(Long jobId, boolean rejected);

    Page<Application> findByJobIdAndRejected(Long jobId, boolean rejected, Pageable pageable);

    Optional<Application> findByJobIdAndCandidateId(Long jobId, Long candidateId);
}
