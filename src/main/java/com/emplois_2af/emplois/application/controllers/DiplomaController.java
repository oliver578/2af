package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.CandidateDto;
import com.emplois_2af.emplois.application.dtos.DiplomaDto;
import com.emplois_2af.emplois.application.services.IAuthService;
import com.emplois_2af.emplois.application.services.ICandidateService;
import com.emplois_2af.emplois.application.services.IDiplomaService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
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
@RequestMapping("/diplomas")
public class DiplomaController {

    @Autowired
    private IDiplomaService diplomaService;
    @Autowired
    private IAuthService authService;

    @PostMapping
    public DiplomaDto create(
            @RequestParam("label") String label,
            @RequestParam("school") String school,
            @RequestParam("yearOfObtaining") String yearOfObtaining,
            Authentication authentication
    ) {
        CandidateDto candidate = null;
        try {
            candidate = authService.connectedCandidate(authentication);
        } catch (AuthenticationException e) {
            throw new RuntimeException(e);
        }
        DiplomaDto diplomaDto = DiplomaDto.builder()
                .label(label)
                .school(school)
                .candidate(candidate)
                .yearOfObtaining(yearOfObtaining)
                .build();
        return diplomaService.create(diplomaDto);
    }

    @GetMapping("/{id}/show")
    public DiplomaDto findById(@PathVariable Long id) {
        return diplomaService.findById(id);
    }

    @GetMapping
    public List<DiplomaDto> findAll() {
        return diplomaService.findAll();
    }

    @GetMapping("/search")
    public Page<DiplomaDto> search(CustomPageRequest pageRequest) {
        return diplomaService.search(pageRequest);
    }

    @GetMapping("/{candidateId}/candidate")
    public List<DiplomaDto> findByCandidateId(@PathVariable Long candidateId) {
        return diplomaService.findByCandidateId(candidateId);
    }

    @GetMapping("/search/{candidateId}/candidate")
    public Page<DiplomaDto> findByCandidateId(@PathVariable Long candidateId, CustomPageRequest pageRequest) {
        return diplomaService.findByCandidateId(candidateId, pageRequest);
    }

    @PutMapping("/{id}")
    public DiplomaDto update(
            @PathVariable Long id,
            @RequestParam("label") String label,
            @RequestParam("school") String school,
            @RequestParam("yearOfObtaining") String yearOfObtaining
    ) {
        DiplomaDto diplomaDto = DiplomaDto.builder()
                .id(id)
                .label(label)
                .school(school)
                .yearOfObtaining(yearOfObtaining)
                .build();
        return diplomaService.update(diplomaDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return diplomaService.delete(id);
    }
}
