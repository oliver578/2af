package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.CandidateDto;
import com.emplois_2af.emplois.application.dtos.CompanyDto;
import com.emplois_2af.emplois.application.mappers.CompanyMapper;
import com.emplois_2af.emplois.application.services.ICompanyService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.Company;
import com.emplois_2af.emplois.domain.ref.Location;
import com.emplois_2af.emplois.infra.repositories.ICompanyRepository;
import com.emplois_2af.emplois.infra.repositories.IJobRepository;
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

@Data
@Service
public class CompanyService implements ICompanyService {

    @Autowired
    private ICompanyRepository companyRepository;
    @Autowired
    private IJobRepository jobRepository;

    @Autowired
    private CompanyMapper companyMapper;
    @Autowired
    private ILocationRepository locationRepository;

    @Override
    public CompanyDto create(CompanyDto companyDto) {
        Company company = Company.builder()
                .firstname(companyDto.getFirstname())
                .lastname(companyDto.getLastname())
                .username(companyDto.getUsername())
                .email(companyDto.getEmail())
                .createdAt(Instant.now())
                .createdBy("")
                .verificationCode(companyDto.getVerificationCode())
                .smsVerificationCode(companyDto.getSmsVerificationCode())
                .password(companyDto.getPassword())
                .dateOfBirth(companyDto.getDateOfBirth())
                .phone(companyDto.getPhone())
                .emailVerifiedAt(Instant.now())
                .createdAt(Instant.now())
                .lastLogin(Instant.now())
                .emailVerified(false)
                .location(companyDto.getLocation())
                .name(companyDto.getName())
                .taxIdentificationNumber(companyDto.getTaxIdentificationNumber())
                .website(companyDto.getWebsite())
                .build();
        return companyMapper.toDto(companyRepository.save(company));
    }

    @Override
    public List<CompanyDto> findAll() {
        return companyRepository.findAll().stream().map(companyMapper::toDto).map(this::infos).toList();
    }

    @Override
    public Page<CompanyDto> search(CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return companyRepository.findAll(pageable).map(companyMapper::toDto).map(this::infos);
    }

    @Override
    public List<CompanyDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public CompanyDto findById(Long id) {
        return companyMapper.toDto(companyRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Company not found with id: " + id)));
    }

    @Override
    public CompanyDto findByEmail(String email) {
        return companyMapper.toDto(companyRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Company not found with id: " + email)));
    }

    @Override
    public CompanyDto update(CompanyDto companyDto) {
        Company company = companyRepository.findById(companyDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Company not found with id: " + companyDto.getId()));

        company.setName(companyDto.getName());
        company.setUpdatedAt(Instant.now());
        company.setLocation(companyDto.getLocation());
        company.setUpdatedBy("");
        company.setTaxIdentificationNumber(companyDto.getTaxIdentificationNumber());
        company.setWebsite(companyDto.getWebsite());

        return companyMapper.toDto(companyRepository.save(company));
    }

    @Override
    public CompanyDto updateCompanyProfile(CompanyDto companyDto) {
         Company company = companyRepository.findById(companyDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Company not found with id: " + companyDto.getId()));

        company.setLocation(companyDto.getLocation());
        company.setFacebook(companyDto.getFacebook());
        company.setLinkedin(companyDto.getLinkedin());
        company.setTwitter(companyDto.getTwitter());
        company.setPinterest(companyDto.getPinterest());
        company.setWebsite(companyDto.getWebsite());
        if(companyDto.getAvatarId() != null) company.setAvatarId(companyDto.getAvatarId());
        if(companyDto.getCoverId() != null) company.setCoverId(companyDto.getCoverId());
        return companyMapper.toDto(companyRepository.save(company));
    }

    @Override
    public boolean delete(Long id) {
        companyRepository.deleteById(id);
        return true;
    }

    private CompanyDto infos(CompanyDto companyDto) {
        long count = jobRepository.findByCompanyId(companyDto.getId()).stream().count();
        companyDto.setJobCount(count);
        return companyDto;
    }
}
