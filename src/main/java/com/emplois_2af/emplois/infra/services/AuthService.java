package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.CandidateDto;
import com.emplois_2af.emplois.application.dtos.CompanyDto;
import com.emplois_2af.emplois.application.dtos.UserDto;
import com.emplois_2af.emplois.application.dtos.auth.AuthRequestDto;
import com.emplois_2af.emplois.application.dtos.auth.RefreshRequestDto;
import com.emplois_2af.emplois.application.mappers.CandidateMapper;
import com.emplois_2af.emplois.application.mappers.CompanyMapper;
import com.emplois_2af.emplois.application.mappers.UserMapper;
import com.emplois_2af.emplois.application.services.IAuthService;
import com.emplois_2af.emplois.application.services.ICandidateService;
import com.emplois_2af.emplois.application.services.ICompanyService;
import com.emplois_2af.emplois.domain.Candidate;
import com.emplois_2af.emplois.domain.Company;
import com.emplois_2af.emplois.domain.User;
import com.emplois_2af.emplois.domain.ref.Sector;
import com.emplois_2af.emplois.infra.repositories.ICandidateRepository;
import com.emplois_2af.emplois.infra.repositories.ICompanyRepository;
import com.emplois_2af.emplois.infra.repositories.IUserRepository;
import com.emplois_2af.emplois.infra.repositories.ref.ISectorRepository;
import lombok.Data;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@Data
public class AuthService implements IAuthService {
    @Autowired
    private IUserRepository userRepository;
    @Autowired
    private ICandidateService candidateService;
    @Autowired
    private ICompanyService companyService;

    @Autowired
    private CandidateMapper candidateMapper;
    @Autowired
    private CompanyMapper companyMapper;
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ICandidateRepository candidateRepository;
    @Autowired
    private ISectorRepository sectorRepository;
    @Autowired
    private ICompanyRepository companyRepository;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private PasswordService passwordService;

    @Override
    public String login(AuthRequestDto authRequest) throws Exception {
        User user = userRepository.findByEmail(authRequest.getUsername()).orElseThrow();
        if (!passwordService.checkPassword(authRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Mot de passe incorrect");
        }
        return jwtService.generateToken(user);
    }

    @Override
    public UserDto connectedUser(Authentication authentication) throws AuthenticationException {

        if (authentication != null && authentication.getPrincipal() instanceof UserDetails userDetails) {
            String email = userDetails.getUsername();
           return userRepository.findByEmail(email).map(userMapper::toDto).orElseThrow();
        }
        throw new AuthenticationException("");
    }

    @Override
    public CandidateDto connectedCandidate(Authentication authentication) throws AuthenticationException {
        if (authentication != null && authentication.getPrincipal() instanceof UserDetails userDetails) {
            String email = userDetails.getUsername();
            return candidateService.findByEmail(email);
        }
        throw new AuthenticationException("");
    }

    @Override
    public CompanyDto connectedCompany(Authentication authentication) throws AuthenticationException {
        if (authentication != null && authentication.getPrincipal() instanceof UserDetails userDetails) {
            String email = userDetails.getUsername();
            return companyService.findByEmail(email);
        }
        throw new AuthenticationException("");
    }

    @Override
    public ResponseEntity<?> refresh(RefreshRequestDto refreshRequest) {
        return ResponseEntity.ok("");

    }

    @Override
    public CandidateDto registerCandidate(CandidateDto candidateDto) {
        if (candidateRepository.findByEmail(candidateDto.getEmail()).isPresent()) {
            throw new RuntimeException("Email déjà utilisé !");
        }
        Candidate candidate = Candidate.builder()
                .firstname(candidateDto.getFirstname())
                .lastname(candidateDto.getLastname())
                .username(candidateDto.getUsername())
                .email(candidateDto.getEmail())
                .password(passwordService.hashPassword(candidateDto.getPassword()))
                .createdAt(Instant.now())
                .emailVerified(false)
                .verificationCode(candidateDto.getVerificationCode())
                .build();

        System.out.println(candidate);

        return candidateMapper.toDto(candidateRepository.save(candidate));
    }

    @Override
    public CompanyDto registerCompany(CompanyDto companyDto) {
        if (companyRepository.findByEmail(companyDto.getEmail()).isPresent()) {
            throw new RuntimeException("Email déjà utilisé !");
        }
        Sector sector = companyDto.getSector() != null ? sectorRepository.findById(companyDto.getSector().getId()).orElse(null) : null;
        Company company = Company.builder()
                .firstname(companyDto.getFirstname())
                .lastname(companyDto.getLastname())
                .username(companyDto.getUsername())
                .email(companyDto.getEmail())
                .name(companyDto.getName())
                .sector(sector)
                .password(passwordService.hashPassword(companyDto.getPassword()))
                .createdAt(Instant.now())
                .emailVerified(false)
                .verificationCode(companyDto.getVerificationCode())
                .build();

        return companyMapper.toDto(companyRepository.save(company));
    }

    @Override
    public CandidateDto register(UserDto user) {
        return null;
    }

    @Override
    public CandidateDto updateCandidatePassword(CandidateDto candidateDto) {
        Candidate candidate = candidateRepository.findById(candidateDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Candidate not found with id: " + candidateDto.getId()));
        candidate.setPassword(passwordService.hashPassword(candidateDto.getPassword()));
        return candidateMapper.toDto(candidateRepository.save(candidate));
    }

    @Override
    public CompanyDto updateCompanyPassword(CompanyDto companyDto) {
        Company company = companyRepository.findById(companyDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Company not found with id: " + companyDto.getId()));
        company.setPassword(passwordService.hashPassword(companyDto.getPassword()));
        return companyMapper.toDto(companyRepository.save(company));
    }


}
