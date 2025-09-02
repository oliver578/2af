package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.ExperienceDto;
import com.emplois_2af.emplois.application.mappers.ExperienceMapper;
import com.emplois_2af.emplois.application.services.IExperienceService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.Candidate;
import com.emplois_2af.emplois.domain.Experience;
import com.emplois_2af.emplois.domain.ref.Country;
import com.emplois_2af.emplois.infra.repositories.ICandidateRepository;
import com.emplois_2af.emplois.infra.repositories.IExperienceRepository;
import com.emplois_2af.emplois.infra.repositories.ref.ICountryRepository;
import com.emplois_2af.emplois.infra.repositories.ref.ILocationRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@Data
public class ExperienceService implements IExperienceService {

    @Autowired
    private IExperienceRepository experienceRepository;
    @Autowired
    private ICandidateRepository candidateRepository;

    @Autowired
    private ILocationRepository locationRepository;

    @Autowired
    private ICountryRepository countryRepository;

    @Autowired
    private ExperienceMapper experienceMapper;

    @Override
    public ExperienceDto create(ExperienceDto experienceDto) {

        Country country = experienceDto.getCandidate() != null ? countryRepository.findById(experienceDto.getCountry().getId()).orElse(null) : null;
        Candidate candidate = experienceDto.getCandidate() != null ? candidateRepository.findById(experienceDto.getCandidate().getId()).orElse(null) : null;
        Experience experience = Experience.builder()
                .company(experienceDto.getCompany())
                .startDate(experienceDto.getStartDate())
                .endDate(experienceDto.getEndDate())
                .job(experienceDto.getJob())
                .createdBy("")
                .createdAt(Instant.now())
                .candidate(candidate)
                .country(country)
                .build();

        return experienceMapper.toDto(experienceRepository.save(experience));
    }

    @Override
    public List<ExperienceDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public ExperienceDto findById(Long id) {
        return experienceMapper.toDto(experienceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Experience not found with id: " + id)));
    }

    @Override
    public List<ExperienceDto> findAll() {
        return experienceRepository.findAll().stream().map(experienceMapper::toDto).toList();
    }

    @Override
    public Page<ExperienceDto> search(CustomPageRequest pageRequest) {

        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return experienceRepository.findAll(pageable).map(experienceMapper::toDto);
    }

    @Override
    public ExperienceDto update(ExperienceDto experienceDto) {
        Country country = experienceDto.getCountry() != null ? countryRepository.findById(experienceDto.getCountry().getId()).orElse(null) : null;
        Candidate candidate = experienceDto.getCandidate() != null ? candidateRepository.findById(experienceDto.getCandidate().getId()).orElse(null) : null;
        Experience experience = experienceRepository.findById(experienceDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Experience not found with id: " + experienceDto.getId()));

        experience.setCompany(experienceDto.getCompany());
        experience.setStartDate(experienceDto.getStartDate());
        experience.setEndDate(experienceDto.getEndDate());
        experience.setJob(experienceDto.getJob());
        experience.setUpdatedAt(Instant.now());
        experience.setUpdatedBy("");
        experience.setCandidate(candidate);
        experience.setCountry(country);

        return experienceMapper.toDto(experienceRepository.save(experience));
    }

    @Override
    public boolean delete(Long id) {
        experienceRepository.deleteById(id);
        return true;
    }

    @Override
    public List<ExperienceDto> findByCandidateId(Long candidateId) {
        return experienceRepository.findByCandidateId(candidateId).stream().map(experienceMapper::toDto).toList();
    }

    @Override
    public Page<ExperienceDto> findByCandidateId(Long candidateId, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return experienceRepository.findByCandidateId(candidateId, pageable).map(experienceMapper::toDto);
    }

}
