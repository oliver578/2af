package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.CandidateDto;
import com.emplois_2af.emplois.application.dtos.ExperienceDto;
import com.emplois_2af.emplois.application.dtos.ref.CountryDto;
import com.emplois_2af.emplois.application.services.IAuthService;
import com.emplois_2af.emplois.application.services.IExperienceService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.infra.repositories.ICandidateRepository;
import lombok.Data;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@Data
@RestController
@RequestMapping("/experiences")
public class ExperienceController {

    @Autowired
    private IExperienceService experienceService;
    @Autowired
    private IAuthService authService;

    @PostMapping
    public ExperienceDto create(
            @RequestParam("company") String company,
            @RequestParam("startDate") Instant startDate,
            @RequestParam("endDate") Instant endDate,
            @RequestParam("job") String job,
            @RequestParam("countryId") Long countryId,
                    Authentication authentication
    ) {
        CandidateDto candidate = null;
        try {
            candidate = authService.connectedCandidate(authentication);
        } catch (AuthenticationException e) {
            throw new RuntimeException(e);
        }
        CountryDto country = CountryDto.builder().id(countryId).build();
        ExperienceDto experienceDto = ExperienceDto.builder()
                .company(company)
                .country(country)
                .startDate(startDate)
                .endDate(endDate)
                .job(job)
                .candidate(candidate)
                .build();
        return experienceService.create(experienceDto);
    }

    @GetMapping("/{id}/show")
    public ExperienceDto findById(@PathVariable Long id) {
        return experienceService.findById(id);
    }

    @GetMapping("/search")
    public Page<ExperienceDto> search(CustomPageRequest pageRequest) {
        return experienceService.search(pageRequest);
    }

    @GetMapping
    public List<ExperienceDto> findAll() {
        return experienceService.findAll();
    }

    @PutMapping("/{id}")
    public ExperienceDto update(
            @PathVariable Long id,
            @RequestParam("label") String label,
            @RequestParam("company") String company,
            @RequestParam("startDate") Instant startDate,
            @RequestParam("endDate") Instant endDate,
            @RequestParam("job") String job,
            @RequestParam("countryId") Long countryId
    ) {
        CountryDto country = CountryDto.builder().id(countryId).build();
        ExperienceDto experienceDto = ExperienceDto.builder()
                .id(id)
                .company(company)
                .country(country)
                .startDate(startDate)
                .endDate(endDate)
                .job(job)
                .build();
        return experienceService.update(experienceDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return experienceService.delete(id);
    }

    @GetMapping("/{candidateId}/candidate")
    public List<ExperienceDto> findByCandidateId(@PathVariable Long candidateId) {
        return experienceService.findByCandidateId(candidateId);
    }

    @GetMapping("/search/{candidateId}/candidate")
    public Page<ExperienceDto> findByCandidateId(@PathVariable Long candidateId, CustomPageRequest pageRequest) {
        return experienceService.findByCandidateId(candidateId, pageRequest);
    }

}
