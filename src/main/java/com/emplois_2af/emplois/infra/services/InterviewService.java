package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.InterviewDto;
import com.emplois_2af.emplois.application.mappers.InterviewMapper;
import com.emplois_2af.emplois.application.services.IInterviewService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.Application;
import com.emplois_2af.emplois.domain.Interview;
import com.emplois_2af.emplois.infra.repositories.IApplicationRepository;
import com.emplois_2af.emplois.infra.repositories.IInterviewRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Data
@Service
public class InterviewService implements IInterviewService {

    @Autowired
    private IInterviewRepository interviewRepository;

    @Autowired
    private InterviewMapper interviewMapper;
    @Autowired
    private IApplicationRepository applicationRepository;

    @Override
    public InterviewDto create(InterviewDto interviewDto) {
        Application application = interviewDto.getApplication() != null ? applicationRepository.findById(interviewDto.getApplication().getId()).orElse(null) : null;
        Interview interview = Interview.builder()
                .name(interviewDto.getName())
                .createdAt(Instant.now())
                .createdBy("")
                .date(Instant.now())
                .application(application)
                .scheduledAt(interviewDto.getScheduledAt())
                .build();
        return interviewMapper.toDto(interviewRepository.save(interview));
    }

    @Override
    public List<InterviewDto> findAll() {
        return interviewRepository.findAll().stream().map(interviewMapper::toDto).toList();
    }

    @Override
    public Page<InterviewDto> search(CustomPageRequest pageRequest) {

        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return interviewRepository.findAll(pageable).map(interviewMapper::toDto);
    }

    @Override
    public List<InterviewDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public InterviewDto findById(Long id) {
        return interviewMapper.toDto(interviewRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Interview not found with id: " + id)));
    }

    @Override
    public InterviewDto update(InterviewDto interviewDto) {
        Application application = interviewDto.getApplication() != null ? applicationRepository.findById(interviewDto.getApplication().getId()).orElse(null) : null;
        Interview interview = interviewRepository.findById(interviewDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Interview not found with id: " + interviewDto.getId()));

        interview.setName(interviewDto.getName());
        interview.setUpdatedBy("");
        interview.setApplication(application);
        interview.setUpdatedAt(Instant.now());
        interview.setDate(Instant.now());
        interview.setScheduledAt(interviewDto.getScheduledAt());
        interview.setScheduledAt(interviewDto.getScheduledAt());

        return interviewMapper.toDto(interviewRepository.save(interview));
    }

    @Override
    public boolean delete(Long id) {
        interviewRepository.deleteById(id);
        return true;
    }

    @Override
    public List<InterviewDto> findByApplicationId(Long applicationId) {
        return interviewRepository.findByApplicationId(applicationId).stream().map(interviewMapper::toDto).toList();
    }

    @Override
    public Page<InterviewDto> findByApplicationId(Long applicationId, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return interviewRepository.findByApplicationId(applicationId, pageable).map(interviewMapper::toDto);
    }
}
