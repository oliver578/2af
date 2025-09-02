package com.emplois_2af.emplois.application.services;

import com.emplois_2af.emplois.application.dtos.CandidateDto;
import com.emplois_2af.emplois.application.dtos.CompanyDto;

public interface ICompanyService extends IService<CompanyDto> {
    CompanyDto findByEmail(String email);
    CompanyDto updateCompanyProfile(CompanyDto companyDto);
}
