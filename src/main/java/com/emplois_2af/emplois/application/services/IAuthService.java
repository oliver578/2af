package com.emplois_2af.emplois.application.services;

import com.emplois_2af.emplois.application.dtos.CandidateDto;
import com.emplois_2af.emplois.application.dtos.CompanyDto;
import com.emplois_2af.emplois.application.dtos.UserDto;
import com.emplois_2af.emplois.application.dtos.auth.AuthRequestDto;
import com.emplois_2af.emplois.application.dtos.auth.RefreshRequestDto;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

public interface IAuthService {
    String login(AuthRequestDto authRequest) throws Exception;

    ResponseEntity<?> refresh(RefreshRequestDto refreshRequest);

    UserDto connectedUser(Authentication authentication) throws AuthenticationException;

    CandidateDto connectedCandidate(Authentication authentication) throws AuthenticationException;

    CompanyDto connectedCompany(Authentication authentication) throws AuthenticationException;


    CandidateDto registerCandidate(CandidateDto candidateDto);

    CompanyDto registerCompany(CompanyDto companyDto);

    CandidateDto register(UserDto user);

    CandidateDto updateCandidatePassword(CandidateDto candidateDto);

    CompanyDto updateCompanyPassword(CompanyDto companyDto);
}
