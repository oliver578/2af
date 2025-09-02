package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.DiplomaDto;
import com.emplois_2af.emplois.application.mappers.DiplomaMapper;
import com.emplois_2af.emplois.application.services.IDiplomaService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.Candidate;
import com.emplois_2af.emplois.domain.Diploma;
import com.emplois_2af.emplois.infra.repositories.ICandidateRepository;
import com.emplois_2af.emplois.infra.repositories.IDiplomaRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@AllArgsConstructor
public class DiplomaService implements IDiplomaService {

    @Autowired
    private IDiplomaRepository diplomaRepository;
    @Autowired
    private ICandidateRepository candidateRepository;

    @Autowired
    private DiplomaMapper diplomaMapper;

    @Override
    public DiplomaDto create(DiplomaDto diplomaDto) {
        Candidate candidate = diplomaDto.getCandidate() != null ? candidateRepository.findById(diplomaDto.getCandidate().getId()).orElse(null) : null;
        Diploma diploma = Diploma.builder()
                .label(diplomaDto.getLabel())
                .school(diplomaDto.getSchool())
                .createdAt(Instant.now())
                .createdBy("")
                .candidate(candidate)
                .yearOfObtaining(diplomaDto.getYearOfObtaining())
                .build();

        return diplomaMapper.toDto(diplomaRepository.save(diploma));
    }

    @Override
    public List<DiplomaDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public DiplomaDto findById(Long id) {
        return diplomaMapper.toDto(diplomaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Diploma not found with id: " + id)));
    }

    @Override
    public List<DiplomaDto> findAll() {
        return diplomaRepository.findAll().stream().map(diplomaMapper::toDto).toList();
    }

    @Override
    public Page<DiplomaDto> search(CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return diplomaRepository.findAll(pageable).map(diplomaMapper::toDto);
    }

    @Override
    public DiplomaDto update(DiplomaDto diplomaDto) {
        Candidate candidate = diplomaDto.getCandidate() != null ? candidateRepository.findById(diplomaDto.getCandidate().getId()).orElse(null) : null;
        Diploma diploma = diplomaRepository.findById(diplomaDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Diploma not found with id: " + diplomaDto.getId()));

        diploma.setLabel(diplomaDto.getLabel());
        diploma.setCandidate(candidate);
        diploma.setSchool(diplomaDto.getSchool());
        diploma.setYearOfObtaining(diplomaDto.getYearOfObtaining());

        return diplomaMapper.toDto(diplomaRepository.save(diploma));
    }

    @Override
    public List<DiplomaDto> findByCandidateId(Long candidateId) {
        return diplomaRepository.findByCandidateId(candidateId).stream().map(diplomaMapper::toDto).toList();
    }

    @Override
    public Page<DiplomaDto> findByCandidateId(Long candidateId, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return diplomaRepository.findByCandidateId(candidateId, pageable).map(diplomaMapper::toDto);
    }

    @Override
    public boolean delete(Long id) {
        diplomaRepository.deleteById(id);
        return true;
    }
}
