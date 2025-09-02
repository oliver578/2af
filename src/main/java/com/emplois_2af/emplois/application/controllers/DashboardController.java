package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.*;
import com.emplois_2af.emplois.application.services.*;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.Company;
import lombok.Data;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
@Data
public class DashboardController {

    @Autowired
    private IAuthService authService;
    @Autowired
    private IApplicationService applicationService;
    @Autowired
    private IJobService jobService;


    @GetMapping("companyData")
    public ResponseEntity<?> companyData(Authentication authentication) throws AuthenticationException {
        CompanyDto company = authService.connectedCompany(authentication);
        int applicationsCount = applicationService.findByCompanyId(company.getId()).size();
        int activeJobsCount = jobService.findByCompanyIdAndActivated(company.getId(), true).size();
        int waitingJobsCount = jobService.findByCompanyIdAndValidatedAndActivated(company.getId(), true, false).size();
        int expiredJobsCount = jobService.findExpiredByCompanyId(company.getId()).size();
        CustomPageRequest pageRequest = CustomPageRequest.builder()
                .page(0)
                .query("")
                .size(10)
                .sortDirection("desc")
                .sortField("id")
                .build();
        Page<ApplicationDto> lastApplications = applicationService.findByCompanyId(company.getId(), pageRequest);

        Map<String, Object> data = new HashMap<>();
        data.put("applicationsCount", applicationsCount);
        data.put("activeJobsCount", activeJobsCount);
        data.put("waitingJobsCount", waitingJobsCount);
        data.put("expiredJobsCount", expiredJobsCount);
        data.put("lastApplications", lastApplications);
        return ResponseEntity.ok(data);
    }

    @GetMapping("candidateData")
    public ResponseEntity<?> candidateData(Authentication authentication) throws AuthenticationException {
        CandidateDto candidate = authService.connectedCandidate(authentication);
        CustomPageRequest pageRequest = CustomPageRequest.builder()
                .page(0)
                .query("")
                .size(10)
                .sortDirection("desc")
                .sortField("id")
                .build();
        Page<ApplicationDto> lastApplications = applicationService.findByCandidateId(candidate.getId(), pageRequest);
        Map<String, Object> data = new HashMap<>();
        data.put("lastApplications", lastApplications);
        return ResponseEntity.ok(data);
    }


}
