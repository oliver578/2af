package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.CompanyDto;
import com.emplois_2af.emplois.application.dtos.DocumentDto;
import com.emplois_2af.emplois.application.dtos.JobDto;
import com.emplois_2af.emplois.application.dtos.ref.*;
import com.emplois_2af.emplois.application.services.*;
import com.emplois_2af.emplois.application.services.ref.*;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.Company;
import com.emplois_2af.emplois.domain.ref.Location;
import lombok.Data;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/jobs")
@Data
public class JobController {

    @Autowired
    private IJobService jobService;
    @Autowired
    private ISectorService sectorService;
    @Autowired
    private ILocationService locationService;

    @Autowired
    private IContractTypeService contractTypeService;

    @Autowired
    private IDocumentService documentService;

    @Autowired
    private ILevelService levelService;

    @Autowired
    private ISkillsService skillsService;

    @Autowired
    private ICompanyService companyService;
    @Autowired
    private IAuthService authService;
    @Autowired
    private IFileService fileService;

    @PostMapping
    public JobDto create(
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("skills") String skills,
            @RequestParam("postNumber") int postNumber,
            @RequestParam("contractTypeId") Long contractTypeId,
            @RequestParam("profession") String profession,
            @RequestParam("levelId") Long levelId,
            @RequestParam("availabilityId") Long availabilityId,
            @RequestParam("experienceYear") int experienceYear,
            @RequestParam("limitDate") Instant limitDate,
            @RequestParam("locationId") Long locationId,
            @RequestParam("salaryId") Long salaryId,
            @RequestParam(value = "sectorId", required = false) Long sectorId,
            @RequestParam(value = "file", required = false) MultipartFile file,
        Authentication authentication

    ) throws AuthenticationException {

        CompanyDto company = authService.connectedCompany(authentication);
        ContractTypeDto contractType = ContractTypeDto.builder().id(contractTypeId).build();
        LevelDto level = LevelDto.builder().id(levelId).build();
        SalaryDto salary = SalaryDto.builder().id(salaryId).build();
        SectorDto sector = SectorDto.builder().id(sectorId).build();
        LocationDto location = LocationDto.builder().id(locationId).build();
        AvailabilityDto availability = AvailabilityDto.builder().id(availabilityId).build();
        JobDto jobDto = JobDto.builder()
                .title(title)
                .skills(skills)
                .postNumber(postNumber)
                .salary(salary)
                .location(location)
                .sector(sector)
                .experienceYear(experienceYear)
                .limitDate(limitDate)
                .description(description)
                .contractType(contractType)
                .profession(profession)
                .availability(availability)
                .level(level)
                .company(company)
                .build();

        jobDto = jobService.create(jobDto);
        //skills.stream().map(sk => skillsService.create(SkillsDto.builder().label(sk).build()));
        //enregistrer les skills et les associer au job

        if (file != null) {
                String path = fileService.storeFile("jobs/"+jobDto.getId(), file);
                if (path != null) {
                    DocumentDto documentDto = DocumentDto.builder()
                            .title(jobDto.getTitle())
                            .path(path)
                            .ownerId(company.getId())
                            .build();
                    jobDto.setDocument(documentService.create(documentDto));
                    jobDto = jobService.update(jobDto);
                }
        }

        return jobDto;
    }

    @GetMapping("/{id}/show")
    public JobDto findById(@PathVariable Long id) {
        return jobService.findById(id);
    }

    @GetMapping
    public List<JobDto> findAll() {
        return jobService.findAll();
    }


    @GetMapping("/search")
    public Page<JobDto> search(CustomPageRequest pageRequest) {
        return jobService.search(pageRequest);
    }

    @GetMapping("public")
    public List<JobDto> findByValidatedAndActivated() {
        return jobService.findByValidatedAndActivated();
    }


    @GetMapping("/public/search")
    public Page<JobDto> findByValidatedAndActivated(CustomPageRequest pageRequest) {
        return jobService.findByValidatedAndActivated(pageRequest);
    }


    @PutMapping("/{id}")
    public JobDto update(
            @PathVariable Long id,
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("skills") String skills,
            @RequestParam("postNumber") int postNumber,
            @RequestParam("contractTypeId") Long contractTypeId,
            @RequestParam("profession") String profession,
            @RequestParam("levelId") Long levelId,
            @RequestParam("availabilityId") Long availabilityId,
            @RequestParam("experienceYear") int experienceYear,
            @RequestParam("limitDate") Instant limitDate,
            @RequestParam("salaryId") Long salaryId,
            @RequestParam("sectorId") Long sectorId,
            @RequestParam("locationId") Long locationId
    ) {
        ContractTypeDto contractType = ContractTypeDto.builder().id(contractTypeId).build();
        LevelDto level = LevelDto.builder().id(levelId).build();
        SalaryDto salary = SalaryDto.builder().id(salaryId).build();
        SectorDto sector = SectorDto.builder().id(sectorId).build();
        LocationDto location = LocationDto.builder().id(locationId).build();
        AvailabilityDto availability = AvailabilityDto.builder().id(availabilityId).build();
        JobDto jobDto = jobService.findById(id);
        jobDto.setTitle(title);
        jobDto.setDescription(description);
        jobDto.setSkills(skills);
        jobDto.setPostNumber(postNumber);
        jobDto.setContractType(contractType);
        jobDto.setProfession(profession);
        jobDto.setLevel(level);
        jobDto.setAvailability(availability);
        jobDto.setSalary(salary);
        jobDto.setSector(sector);
        jobDto.setLocation(location);
        jobDto = jobService.update(jobDto);
        //skills.stream().map(sk => skillsService.create(SkillsDto.builder().label(sk).build()));
        //enregistrer les skills et les associer au job
        return jobDto;
    }

    @PutMapping("/{id}/activate")
    public JobDto updateActivate(@PathVariable Long id) {
        return jobService.updateActivate(id);
    }

    @PutMapping("/{id}/unActivate")
    public JobDto updateDeactivate(@PathVariable Long id) {
        return jobService.updateDeactivate(id);
    }

    @PutMapping("/{id}/validate")
    public JobDto updateValidate(@PathVariable Long id) {
        return jobService.updateValidate(id);
    }

    @PutMapping("/{id}/unValidate")
    public JobDto updateInvalidate(@PathVariable Long id) {
        return jobService.updateInvalidate(id);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return jobService.delete(id);
    }


    @GetMapping("/{contractTypeId}/contractType")
    public List<JobDto> findByContractTypeId(@PathVariable Long contractTypeId) {
        return jobService.findByContractTypeId(contractTypeId);
    }

    @GetMapping("/search/{applicationId}/application")
    public Page<JobDto> findByContractTypeId(@PathVariable Long contractTypeId, CustomPageRequest pageRequest) {
        return jobService.findByContractTypeId(contractTypeId, pageRequest);
    }

    @GetMapping("/{documentId}/document")
    public List<JobDto> findByDocumentIdId(@PathVariable Long documentId) {
        return jobService.findByDocumentId(documentId);
    }

    @GetMapping("/search/{documentId}/document")
    public Page<JobDto> findByDocumentId(@PathVariable Long documentId, CustomPageRequest pageRequest) {
        return jobService.findByDocumentId(documentId, pageRequest);
    }

    @GetMapping("/{levelId}/level")
    public List<JobDto> findByLevelId(@PathVariable Long levelId) {
        return jobService.findByLevelId(levelId);
    }

    @GetMapping("/search/{levelId}/level")
    public Page<JobDto> findByLevelId(@PathVariable Long levelId, CustomPageRequest pageRequest) {
        return jobService.findByLevelId(levelId, pageRequest);
    }

    @GetMapping("/{companyId}/company")
    public List<JobDto> findByCompanyId(@PathVariable Long companyId) {
        return jobService.findByCompanyId(companyId);
    }

    @GetMapping("/search/{companyId}/company")
    public Page<JobDto> findByCompanyId(@PathVariable Long companyId, CustomPageRequest pageRequest) {
        return jobService.findByCompanyId(companyId, pageRequest);
    }

    @GetMapping("/suggested/{sectorId}/sector")
    public List<JobDto> findBySectorId(@PathVariable Long sectorId) {
        return jobService.findBySectorId(sectorId);
    }

    @GetMapping("/suggested/search/{sectorId}/sector")
    public Page<JobDto> findBySectorId(@PathVariable Long sectorId, CustomPageRequest pageRequest) {
        return jobService.findBySectorId(sectorId, pageRequest);
    }

    @GetMapping("/suggested/{candidateId}/candidate")
    public List<JobDto> findByCandidateId(@PathVariable Long candidateId) {
        return jobService.findByValidatedAndActivated();
    }

    @GetMapping("/suggested/search/{candidateId}/candidate")
    public Page<JobDto> findByCandidateId(@PathVariable Long candidateId, CustomPageRequest pageRequest) {
        return jobService.findByValidatedAndActivated(pageRequest);
    }

    @GetMapping("/validated")
    public List<JobDto> findByValidated() {
        return jobService.findByValidated(true);
    }

    @GetMapping("/search/validated")
    public Page<JobDto> findByValidated(CustomPageRequest pageRequest) {
        return jobService.findByValidated(true, pageRequest);
    }

    @GetMapping("/unvalidated")
    public List<JobDto> findByUnvalidated() {
        return jobService.findByValidated(false);
    }

    @GetMapping("/search/unvalidated")
    public Page<JobDto> findByUnvalidated(CustomPageRequest pageRequest) {
        return jobService.findByValidated(false, pageRequest);
    }

    @GetMapping("/activated")
    public List<JobDto> findByActivated() {
        return jobService.findByActivated(true);
    }

    @GetMapping("/search/activated")
    public Page<JobDto> findByActivated(CustomPageRequest pageRequest) {
        return jobService.findByActivated(true, pageRequest);
    }

    @GetMapping("/unactivated")
    public List<JobDto> findByUnactivated() {
        return jobService.findByActivated(false);
    }

    @GetMapping("/search/unactivated")
    public Page<JobDto> findByUnactivated(CustomPageRequest pageRequest) {
        return jobService.findByActivated(false, pageRequest);
    }

    // Jobs activated
    @GetMapping("/activated/{companyId}")
    public List<JobDto> findByCompanyIdAndActivated(@PathVariable Long companyId) {
        return jobService.findByCompanyIdAndActivated(companyId, true);
    }

    @GetMapping("/search/activated/{companyId}")
    public Page<JobDto> findByCompanyIdAndActivated(@PathVariable Long companyId, CustomPageRequest pageRequest) {
        return jobService.findByCompanyIdAndActivated(companyId, true, pageRequest);
    }

    // Jobs unactivated
    @GetMapping("/unactivated/{companyId}")
    public List<JobDto> findByCompanyIdAndUnactivated(@PathVariable Long companyId) {
        return jobService.findByCompanyIdAndActivated(companyId, false);
    }

    @GetMapping("/search/unactivated/{companyId}")
    public Page<JobDto> findByCompanyIdAndUnactivated(@PathVariable Long companyId, CustomPageRequest pageRequest) {
        return jobService.findByCompanyIdAndActivated(companyId, false, pageRequest);
    }

    // Jobs validated
    @GetMapping("/validated/{companyId}")
    public List<JobDto> findByCompanyIdAndValidated(@PathVariable Long companyId) {
        return jobService.findByCompanyIdAndValidated(companyId, true);
    }

    @GetMapping("/search/validated/{companyId}")
    public Page<JobDto> findByCompanyIdAndValidated(@PathVariable Long companyId, CustomPageRequest pageRequest) {
        return jobService.findByCompanyIdAndValidated(companyId, true, pageRequest);
    }

    // Jobs unvalidated
    @GetMapping("/unvalidated/{companyId}")
    public List<JobDto> findByCompanyIdAndUnvalidated(@PathVariable Long companyId) {
        return jobService.findByCompanyIdAndValidated(companyId, false);
    }

    @GetMapping("/search/unvalidated/{companyId}")
    public Page<JobDto> findByCompanyIdAndUnvalidated(@PathVariable Long companyId, CustomPageRequest pageRequest) {
        return jobService.findByCompanyIdAndValidated(companyId, false, pageRequest);
    }

    @GetMapping("/filter")
    public Page<JobDto> filter(
            @RequestParam(required = false) Long sectorId,
            @RequestParam(required = false) Long availabilityId,
            @RequestParam(required = false) Long salaryId,
            CustomPageRequest pageRequest) {
        return jobService.filter(sectorId, availabilityId, salaryId, pageRequest);
    }

}
