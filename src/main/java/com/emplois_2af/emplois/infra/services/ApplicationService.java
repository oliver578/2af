package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.ApplicationDto;
import com.emplois_2af.emplois.application.mappers.ApplicationMapper;
import com.emplois_2af.emplois.application.services.IApplicationService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.Application;
import com.emplois_2af.emplois.domain.Candidate;
import com.emplois_2af.emplois.domain.Job;
import com.emplois_2af.emplois.infra.repositories.IApplicationRepository;
import com.emplois_2af.emplois.infra.repositories.ICandidateRepository;
import com.emplois_2af.emplois.infra.repositories.IJobRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Data
@Service
public class ApplicationService implements IApplicationService {

    @Autowired
    private IApplicationRepository applicationRepository;
    @Autowired
    private IJobRepository jobRepository;
    @Autowired
    private ICandidateRepository candidateRepository;

    @Autowired
    private ApplicationMapper applicationMapper;

    @Override
    public ApplicationDto create(ApplicationDto applicationDto) {
        Job job = applicationDto.getJob() != null ? jobRepository.findById(applicationDto.getJob().getId()).orElse(null) : null;
        Candidate candidate = applicationDto.getCandidate() != null ? candidateRepository.findById(applicationDto.getCandidate().getId()).orElse(null) : null;
        Application application = Application.builder()
                .appliedAt(Instant.now())
                .createdBy("")
                .createdAt(Instant.now())
                .job(job)
                .candidate(candidate)
                .build();
        return applicationMapper.toDto(applicationRepository.save(application));
    }

    @Override
    public List<ApplicationDto> findAll() {
        return applicationRepository.findAll().stream().map(applicationMapper::toDto).toList();
    }

    @Override
    public Page<ApplicationDto> search(CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return applicationRepository.findAll(pageable).map(applicationMapper::toDto);
    }

    @Override
    public List<ApplicationDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public ApplicationDto findById(Long id) {
        return applicationMapper.toDto(applicationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Application not found with id: " + id)));
    }

    @Override
    public ApplicationDto update(ApplicationDto applicationDto) {

        Job job = applicationDto.getJob() != null ? jobRepository.findById(applicationDto.getJob().getId()).orElse(null) : null;
        Candidate candidate = applicationDto.getJob() != null ? candidateRepository.findById(applicationDto.getJob().getId()).orElse(null) : null;
        Application application = applicationRepository.findById(applicationDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Application not found with id: " + applicationDto.getId()));

        application.setAppliedAt(applicationDto.getAppliedAt());
        application.setJob(job);
        application.setUpdatedAt(Instant.now());
        application.setUpdatedBy("");
        application.setCandidate(candidate);

        return applicationMapper.toDto(applicationRepository.save(application));
    }

    @Override
    public ApplicationDto updateShortList(ApplicationDto applicationDto) {

        Application application = applicationRepository.findById(applicationDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Application not found with id: " + applicationDto.getId()));
        application.setShortListed(true);
        return applicationMapper.toDto(applicationRepository.save(application));
    }

    @Override
    public ApplicationDto updateReject(ApplicationDto applicationDto) {

        Application application = applicationRepository.findById(applicationDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Application not found with id: " + applicationDto.getId()));
        application.setRejected(true);
        return applicationMapper.toDto(applicationRepository.save(application));
    }

    @Override
    public ApplicationDto updateInterviewed(ApplicationDto applicationDto) {

        Application application = applicationRepository.findById(applicationDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Application not found with id: " + applicationDto.getId()));
        application.setInterviewed(true);
        return applicationMapper.toDto(applicationRepository.save(application));
    }

    @Override
    public ApplicationDto updateAccept(ApplicationDto applicationDto) {

        Application application = applicationRepository.findById(applicationDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Application not found with id: " + applicationDto.getId()));
        application.setAccepted(true);
        return applicationMapper.toDto(applicationRepository.save(application));
    }

    @Override
    public boolean delete(Long id) {
        applicationRepository.deleteById(id);
        return true;
    }

    @Override
    public List<ApplicationDto> findByCandidateId(Long candidateId) {
        return applicationRepository.findByCandidateId(candidateId).stream().map(applicationMapper::toDto).toList();
    }

    @Override
    public Page<ApplicationDto> findByCandidateId(Long candidateId, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return applicationRepository.findByCandidateId(candidateId, pageable).map(applicationMapper::toDto);
    }

    @Override
    public List<ApplicationDto> findByJobId(Long candidateId) {
        return applicationRepository.findByCandidateId(candidateId).stream().map(applicationMapper::toDto).toList();
    }

    @Override
    public Page<ApplicationDto> findByJobId(Long jobId, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return applicationRepository.findByJobId(jobId, pageable).map(applicationMapper::toDto);
    }

    @Override
    public Page<ApplicationDto> findByCompanyId(Long companyId, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return applicationRepository.findByCompanyId(companyId, pageable).map(applicationMapper::toDto);
    }

    @Override
    public List<ApplicationDto> findByCompanyId(Long companyId) {
        return applicationRepository.findByCompanyId(companyId).stream().map(applicationMapper::toDto).toList();
    }

    @Override
    public List<ApplicationDto> findByAccepted(boolean accepted) {
        return applicationRepository.findByAccepted(accepted).stream().map(applicationMapper::toDto).toList();
    }

    @Override
    public Page<ApplicationDto> findByAccepted(boolean accepted, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return applicationRepository.findByAccepted(accepted, pageable).map(applicationMapper::toDto);
    }

    @Override
    public List<ApplicationDto> findByInterviewed(boolean interviewed) {
        return applicationRepository.findByInterviewed(interviewed).stream().map(applicationMapper::toDto).toList();
    }

    @Override
    public Page<ApplicationDto> findByInterviewed(boolean interviewed, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return applicationRepository.findByInterviewed(interviewed, pageable).map(applicationMapper::toDto);
    }

    @Override
    public List<ApplicationDto> findByShortListed(boolean shortListed) {
        return applicationRepository.findByShortListed(shortListed).stream().map(applicationMapper::toDto).toList();
    }

    @Override
    public Page<ApplicationDto> findByShortListed(boolean shortListed, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return applicationRepository.findByShortListed(shortListed, pageable).map(applicationMapper::toDto);
    }

    @Override
    public List<ApplicationDto> findByRejected(boolean rejected) {
        return applicationRepository.findByRejected(rejected).stream().map(applicationMapper::toDto).toList();
    }

    @Override
    public Page<ApplicationDto> findByRejected(boolean rejected, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return applicationRepository.findByRejected(rejected, pageable).map(applicationMapper::toDto);
    }


    //////////////////////////////////////////////
    @Override
    public List<ApplicationDto> findByJobIdAndAccepted(Long jobId, boolean accepted) {
        return applicationRepository.findByJobIdAndAccepted(jobId, accepted).stream().map(applicationMapper::toDto).toList();
    }

    @Override
    public Page<ApplicationDto> findByJobIdAndAccepted(Long jobId, boolean accepted, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return applicationRepository.findByJobIdAndAccepted(jobId, accepted, pageable)
                .map(applicationMapper::toDto);
    }

    @Override
    public List<ApplicationDto> findByJobIdAndInterviewed(Long jobId, boolean interviewed) {
        return applicationRepository.findByJobIdAndInterviewed(jobId, interviewed).stream().map(applicationMapper::toDto).toList();
    }

    @Override
    public Page<ApplicationDto> findByJobIdAndInterviewed(Long jobId, boolean interviewed, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return applicationRepository.findByJobIdAndInterviewed(jobId, interviewed, pageable)
                .map(applicationMapper::toDto);
    }

    @Override
    public List<ApplicationDto> findByJobIdAndShortListed(Long jobId, boolean shortListed) {
        return applicationRepository.findByJobIdAndShortListed(jobId, shortListed).stream().map(applicationMapper::toDto).toList();
    }

    @Override
    public Page<ApplicationDto> findByJobIdAndShortListed(Long jobId, boolean shortListed, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return applicationRepository.findByJobIdAndShortListed(jobId, shortListed, pageable)
                .map(applicationMapper::toDto);
    }

    @Override
    public List<ApplicationDto> findByJobIdAndRejected(Long jobId, boolean rejected) {
        return applicationRepository.findByJobIdAndRejected(jobId, rejected).stream().map(applicationMapper::toDto).toList();
    }

    @Override
    public Page<ApplicationDto> findByJobIdAndRejected(Long jobId, boolean rejected, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return applicationRepository.findByJobIdAndRejected(jobId, rejected, pageable)
                .map(applicationMapper::toDto);
    }

    @Override
    public Optional<ApplicationDto> findByJobIdAndCandidateId(Long jobId, Long candidateId) {
        return applicationRepository.findByJobIdAndCandidateId(jobId, candidateId).map(applicationMapper::toDto);
    }


}
