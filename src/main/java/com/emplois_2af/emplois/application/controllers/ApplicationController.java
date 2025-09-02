package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.ApplicationDto;
import com.emplois_2af.emplois.application.dtos.CandidateDto;
import com.emplois_2af.emplois.application.dtos.JobDto;
import com.emplois_2af.emplois.application.dtos.UserDto;
import com.emplois_2af.emplois.application.services.IApplicationService;
import com.emplois_2af.emplois.application.services.IAuthService;
import com.emplois_2af.emplois.application.services.ICandidateService;
import com.emplois_2af.emplois.application.services.IJobService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private IApplicationService applicationService;
    @Autowired
    private ICandidateService candidateService;
    @Autowired
    private IJobService jobService;
    @Autowired
    private IAuthService authService;

    @PostMapping
    public ApplicationDto create(
            @RequestParam("jobId") Long jobId,
            @RequestParam("candidateId") Long candidateId
    ) {
        JobDto job = JobDto.builder().id(jobId).build();
        CandidateDto candidate = candidateService.findById(candidateId);
        ApplicationDto applicationDto = ApplicationDto.builder()
                .appliedAt(Instant.now())
                .job(job)
                .candidate(candidate)
                .build();
        return applicationService.create(applicationDto);
    }

    @GetMapping("/{id}/show")
    public ApplicationDto findById(@PathVariable Long id) {
        return applicationService.findById(id);
    }

    @GetMapping("/{jobId}/applied")
    public ApplicationDto checkApplied(@PathVariable Long jobId, Authentication authentication) {
        UserDto currentUser = null;
        try {
            currentUser = authService.connectedUser(authentication);
            return applicationService.findByJobIdAndCandidateId(jobId, currentUser.getId()).orElse(null);
        } catch (AuthenticationException e) {
            System.out.println(e.getCause().getLocalizedMessage());
            return null;
        }
    }

    @GetMapping
    public List<ApplicationDto> findAll() {
        return applicationService.findAll();
    }

    @GetMapping("/search")
    public Page<ApplicationDto> search(@ModelAttribute CustomPageRequest pageRequest) {
        return applicationService.search(pageRequest);
    }

    @PutMapping("/{id}")
    public ApplicationDto update(
            @PathVariable Long id,
            @RequestParam("jobId") Long jobId,
            @RequestParam("candidateId") Long candidateId
    ) {
        JobDto job = JobDto.builder().id(jobId).build();
        CandidateDto candidate = candidateService.findById(candidateId);
        ApplicationDto applicationDto = applicationService.findById(id);
        applicationDto.setJob(job);
        applicationDto.setCandidate(candidate);
        return applicationService.update(applicationDto);
    }

    @PutMapping("/{id}/shortList")
    public ApplicationDto updateShortList(@RequestBody ApplicationDto applicationDto) {
        return applicationService.updateShortList(applicationDto);
    }

    @PutMapping("/{id}/interview")
    public ApplicationDto updateInterviewed(@RequestBody ApplicationDto applicationDto) {
        return applicationService.updateInterviewed(applicationDto);
    }

    @PutMapping("/{id}/accept")
    public ApplicationDto updateAccept(@RequestBody ApplicationDto applicationDto) {
        return applicationService.updateAccept(applicationDto);
    }

    @PutMapping("/{id}/reject")
    public ApplicationDto updateReject(@RequestBody ApplicationDto applicationDto) {
        return applicationService.updateReject(applicationDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return applicationService.delete(id);
    }

    @GetMapping("/{candidateId}/candidate")
    public List<ApplicationDto> findByCandidateId(@PathVariable Long candidateId) {
        return applicationService.findByCandidateId(candidateId);
    }

    @GetMapping("/search/{candidateId}/candidate")
    public Page<ApplicationDto> findByCandidateId(@PathVariable Long candidateId, @ModelAttribute CustomPageRequest pageRequest) {
        return applicationService.findByCandidateId(candidateId, pageRequest);
    }

    @GetMapping("/{jobId}/job")
    public List<ApplicationDto> findByJobId(@PathVariable Long jobId) {
        return applicationService.findByJobId(jobId);
    }

    @GetMapping("/search/{jobId}/job")
    public Page<ApplicationDto> findByJobId(@PathVariable Long jobId, @ModelAttribute CustomPageRequest pageRequest) {
        return applicationService.findByJobId(jobId, pageRequest);
    }

    @GetMapping("/{companyId}/company")
    public List<ApplicationDto> findByCompanyId(@PathVariable Long companyId) {
        return applicationService.findByCompanyId(companyId);
    }

    @GetMapping("/search/{companyId}/company")
    public Page<ApplicationDto> findByCompanyId(@PathVariable Long companyId, @ModelAttribute CustomPageRequest pageRequest) {
        return applicationService.findByCompanyId(companyId, pageRequest);
    }

    @GetMapping("/accepted")
    public List<ApplicationDto> findByAccepted() {
        return applicationService.findByAccepted(true);
    }

    @GetMapping("/search/accepted")
    public Page<ApplicationDto> findByAccepted(@ModelAttribute CustomPageRequest pageRequest) {
        return applicationService.findByAccepted(true, pageRequest);
    }

    @GetMapping("/interviewed")
    public List<ApplicationDto> findByInterviewed() {
        return applicationService.findByInterviewed(true);
    }

    @GetMapping("/search/interviewed")
    public Page<ApplicationDto> findByInterviewed(@ModelAttribute CustomPageRequest pageRequest) {
        return applicationService.findByInterviewed(true, pageRequest);
    }

    @GetMapping("/shortListed")
    public List<ApplicationDto> findByShortListed() {
        return applicationService.findByShortListed(true);
    }

    @GetMapping("/search/shortListed")
    public Page<ApplicationDto> findByShortListed(@ModelAttribute CustomPageRequest pageRequest) {
        return applicationService.findByShortListed(true, pageRequest);
    }

    @GetMapping("/rejected")
    public List<ApplicationDto> findByRejected() {
        return applicationService.findByRejected(true);
    }

    @GetMapping("/search/rejected")
    public Page<ApplicationDto> findByRejected(@ModelAttribute CustomPageRequest pageRequest) {
        return applicationService.findByRejected(true, pageRequest);
    }

    // Applications accepted
    @GetMapping("/accepted/{jobId}/job")
    public List<ApplicationDto> findByJobIdAndAccepted(@PathVariable Long jobId) {
        return applicationService.findByJobIdAndAccepted(jobId, true);
    }

    @GetMapping("/search/accepted/{jobId}/job")
    public Page<ApplicationDto> findByJobIdAndAccepted(@PathVariable Long jobId, CustomPageRequest pageRequest) {
        return applicationService.findByJobIdAndAccepted(jobId, true, pageRequest);
    }

    // Applications interviewed
    @GetMapping("/interviewed/{jobId}/job")
    public List<ApplicationDto> findByJobIdAndInterviewed(@PathVariable Long jobId) {
        return applicationService.findByJobIdAndInterviewed(jobId, true);
    }

    @GetMapping("/search/interviewed/{jobId}/job")
    public Page<ApplicationDto> findByJobIdAndInterviewed(@PathVariable Long jobId, CustomPageRequest pageRequest) {
        return applicationService.findByJobIdAndInterviewed(jobId, true, pageRequest);
    }

    // Applications shortListed
    @GetMapping("/shortListed/{jobId}/job")
    public List<ApplicationDto> findByJobIdAndShortListed(@PathVariable Long jobId) {
        return applicationService.findByJobIdAndShortListed(jobId, true);
    }

    @GetMapping("/search/shortListed/{jobId}/job")
    public Page<ApplicationDto> findByJobIdAndShortListed(@PathVariable Long jobId, CustomPageRequest pageRequest) {
        return applicationService.findByJobIdAndShortListed(jobId, true, pageRequest);
    }

    // Applications rejected
    @GetMapping("/rejected/{jobId}/job")
    public List<ApplicationDto> findByJobIdAndRejected(@PathVariable Long jobId) {
        return applicationService.findByJobIdAndRejected(jobId, true);
    }

    @GetMapping("/search/rejected/{jobId}/job")
    public Page<ApplicationDto> findByJobIdAndRejected(@PathVariable Long jobId, CustomPageRequest pageRequest) {
        return applicationService.findByJobIdAndRejected(jobId, true, pageRequest);
    }
}
