package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.ApplicationDto;
import com.emplois_2af.emplois.application.dtos.CandidateDto;
import com.emplois_2af.emplois.application.dtos.CompanyDto;
import com.emplois_2af.emplois.application.services.*;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/home")
@Data
public class HomeController {

    @Autowired
    private IAuthService authService;
    @Autowired
    private ICandidateService candidateService;
    @Autowired
    private ICompanyService companyService;
    @Autowired
    private IJobService jobService;

    @GetMapping("statsData")
    public ResponseEntity<?> statsData(Authentication authentication) throws AuthenticationException {
        Map<String, Object> data = new HashMap<>();
        data.put("jobCount", jobService.findAll().size());
        data.put("companyCount", companyService.findAll().size());
        data.put("candidateCount", candidateService.findAll().size());
        data.put("newJobCount", jobService.findByValidatedAndActivated().size());
        return ResponseEntity.ok(data);
    }
}
