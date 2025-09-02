package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.JobDto;
import com.emplois_2af.emplois.application.mappers.JobMapper;
import com.emplois_2af.emplois.application.services.IJobService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.*;
import com.emplois_2af.emplois.domain.ref.*;
import com.emplois_2af.emplois.infra.repositories.*;
import com.emplois_2af.emplois.infra.repositories.ref.*;
import jakarta.persistence.criteria.Predicate;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Data
@Service
public class JobService implements IJobService {

    @Autowired
    private IJobRepository jobRepository;
    @Autowired
    private ICandidateRepository candidateRepository;

    @Autowired
    private ISalaryRepository salaryRepository;
    @Autowired
    private ICompanyRepository companyRepository;

    @Autowired
    private JobMapper jobMapper;
    @Autowired
    private ISectorRepository sectorRepository;
    @Autowired
    private ILevelRepository levelRepository;
    @Autowired
    private IContractTypeRepository contractTypeRepository;
    @Autowired
    private ILocationRepository locationRepository;
    @Autowired
    private IDocumentRepository documentRepository;
    @Autowired
    private IProfessionRepository professionRepository;
    @Autowired
    private IAvailabilityRepository availabilityRepository;
    @Autowired
    private ISkillsRepository skillsRepository;
    @Autowired
    private IApplicationRepository applicationRepository;

    @Override
    public JobDto create(JobDto jobDto) {
        Company company = jobDto.getCompany() != null ? companyRepository.findById(jobDto.getCompany().getId()).orElse(null) : null;
        Availability availability = jobDto.getAvailability() != null ? availabilityRepository.findById(jobDto.getAvailability().getId()).orElse(null) : null;
        Sector sector = jobDto.getAvailability() != null ? sectorRepository.findById(jobDto.getSector().getId()).orElse(null) : null;
        Document document = jobDto.getDocument() != null ? documentRepository.findById(jobDto.getDocument().getId()).orElse(null) : null;
        ContractType contractType = jobDto.getContractType() != null ? contractTypeRepository.findById(jobDto.getContractType().getId()).orElse(null) : null;
        Level level = jobDto.getLevel() != null ? levelRepository.findById(jobDto.getLevel().getId()).orElse(null) : null;
        Salary salary = jobDto.getSalary() != null ? salaryRepository.findById(jobDto.getSalary().getId()).orElse(null) : null;
        Location location = jobDto.getSalary() != null ? locationRepository.findById(jobDto.getLocation().getId()).orElse(null) : null;
        Job job = Job.builder()
                .title(jobDto.getTitle())
                .description(jobDto.getDescription())
                .skills(jobDto.getSkills())
                .view(jobDto.getView())
                .contractType(contractType)
                .limitDate(jobDto.getLimitDate())
                .location(location)
                .postNumber(jobDto.getPostNumber())
                .salary(salary)
                .experienceYear(jobDto.getExperienceYear())
                .createdAt(Instant.now())
                .createdBy("")
                .availability(availability)
                .contractType(contractType)
                .document(document)
                .profession(jobDto.getProfession())
                .level(level)
                .company(company)
                .sector(sector)
                .build();
        System.out.println(job);
        return jobMapper.toDto(jobRepository.save(job));
    }

    @Override
    public List<JobDto> findAll() {
        return jobRepository.findAll().stream().map(jobMapper::toDto).toList();
    }

    @Override
    public Page<JobDto> search(CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return jobRepository.findAll(pageable).map(jobMapper::toDto);
    }

    @Override
    public List<JobDto> findByValidatedAndActivated() {
        return jobRepository.findByValidatedAndActivated(true, true).stream().map(jobMapper::toDto).toList();
    }

    @Override
    public Page<JobDto> findByValidatedAndActivated(CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return jobRepository.findByValidatedAndActivated(true, true, pageable).map(jobMapper::toDto);
    }



    @Override
    public List<JobDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public JobDto findById(Long id) {
        return jobMapper.toDto(jobRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Job not found with id: " + id)));
    }

    @Override
    public JobDto update(JobDto jobDto) {
        Sector sector = jobDto.getAvailability() != null ? sectorRepository.findById(jobDto.getSector().getId()).orElse(null) : null;
        Availability availability = jobDto.getAvailability() != null ? availabilityRepository.findById(jobDto.getAvailability().getId()).orElse(null) : null;
        Document document = jobDto.getDocument() != null ? documentRepository.findById(jobDto.getDocument().getId()).orElse(null) : null;
        Level level = jobDto.getLevel() != null ? levelRepository.findById(jobDto.getLevel().getId()).orElse(null) : null;
        ContractType contractType = jobDto.getContractType() != null ? contractTypeRepository.findById(jobDto.getContractType().getId()).orElse(null) : null;
        Salary salary = jobDto.getSalary() != null ? salaryRepository.findById(jobDto.getSalary().getId()).orElse(null) : null;
        Location location = jobDto.getSalary() != null ? locationRepository.findById(jobDto.getLocation().getId()).orElse(null) : null;
        Job job = jobRepository.findById(jobDto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Job not found with id: " + jobDto.getId()));

        job.setTitle(jobDto.getTitle());
        job.setSkills(jobDto.getSkills());
        job.setSalary(salary);
        job.setSector(sector);
        job.setLocation(location);
        job.setValidated(jobDto.isValidated());
        job.setActivated(jobDto.isActivated());
        job.setPublishedAt(Instant.now());
        job.setExperienceYear(jobDto.getExperienceYear());
        job.setDescription(jobDto.getDescription());
        job.setPostNumber(job.getPostNumber());
        job.setView(jobDto.getView());
        job.setLimitDate(jobDto.getLimitDate());
        job.setUpdatedAt(Instant.now());
        job.setUpdatedBy("");
        job.setContractType(contractType);
        job.setLocation(job.getLocation());
        job.setDocument(document);
        job.setProfession(jobDto.getProfession());
        job.setLevel(level);
        job.setAvailability(availability);
        job.setLevel(level);
        return jobMapper.toDto(jobRepository.save(job));
    }

    @Override
    public JobDto updateValidate(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Job not found with id: " + id));
        job.setValidated(true);
        return jobMapper.toDto(jobRepository.save(job));
    }

    @Override
    public JobDto updateInvalidate(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Job not found with id: " + id));
        job.setValidated(false);
        return jobMapper.toDto(jobRepository.save(job));
    }

    @Override
    public JobDto updateActivate(Long id) {
        Job job = jobRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Job not found with id: " + id));
        job.setActivated(true);
        return jobMapper.toDto(jobRepository.save(job));
    }

    @Override
    public JobDto updateDeactivate(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Job not found with id: " + id));
        job.setValidated(true);
        return jobMapper.toDto(jobRepository.save(job));
    }


    @Override
    public boolean delete(Long id) {
        jobRepository.deleteById(id);
        return true;
    }

    @Override
    public List<JobDto> findByContractTypeId(Long contractTypeId) {
        return jobRepository.findByContractTypeId(contractTypeId).stream().map(jobMapper::toDto).toList();
    }

    @Override
    public Page<JobDto> findByContractTypeId(Long contractTypeId, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return jobRepository.findByContractTypeId(contractTypeId, pageable).map(jobMapper::toDto);
    }

    @Override
    public List<JobDto> findByDocumentId(Long documentId) {
        return jobRepository.findByDocumentId(documentId).stream().map(jobMapper::toDto).toList();
    }

    @Override
    public Page<JobDto> findByDocumentId(Long documentId, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return jobRepository.findByDocumentId(documentId, pageable).map(jobMapper::toDto);
    }

    @Override
    public List<JobDto> findByLevelId(Long levelId) {
        return jobRepository.findByLevelId(levelId).stream().map(jobMapper::toDto).toList();
    }

    @Override
    public Page<JobDto> findByLevelId(Long levelId, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return jobRepository.findByLevelId(levelId, pageable).map(jobMapper::toDto);
    }

    @Override
    public List<JobDto> findByCompanyId(Long companyId) {
        return jobRepository.findByCompanyId(companyId).stream().map(jobMapper::toDto).toList();
    }

    @Override
    public Page<JobDto> findByCompanyId(Long companyId, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return jobRepository.findByCompanyId(companyId, pageable).map(jobMapper::toDto).map(this::infos);
    }

    private JobDto infos(JobDto jobDto) {
        List<Application> applications = applicationRepository.findByJobId(jobDto.getId());
        jobDto.setApplicationsCount(applications.size());
        return jobDto;
    }

    @Override
    public List<JobDto> findBySectorId(Long sectorId) {
         return jobRepository.findBySectorId(sectorId).stream().map(jobMapper::toDto).toList();
    }

    @Override
    public Page<JobDto> findBySectorId(Long sectorId, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return jobRepository.findBySectorId(sectorId, pageable).map(jobMapper::toDto);
    }

    @Override
    public List<JobDto> findBySectorIdAndActivatedAndValidated(Long sectorId) {
        return jobRepository.findBySectorIdAndActivatedTrueAndValidatedTrue(sectorId).stream().map(jobMapper::toDto).toList();
    }

    @Override
    public Page<JobDto> findBySectorIdAndActivatedAndValidated(Long sectorId, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return jobRepository.findBySectorIdAndActivatedTrueAndValidatedTrue(sectorId, pageable).map(jobMapper::toDto);
    }

    @Override
    public List<JobDto> findByValidated(boolean validated) {
        return jobRepository.findByValidated(validated).stream().map(jobMapper::toDto).toList();
    }

    @Override
    public Page<JobDto> findByValidated(boolean validated, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return jobRepository.findByValidated(validated, pageable).map(jobMapper::toDto);
    }

    @Override
    public List<JobDto> findByActivated(boolean activated) {
        return jobRepository.findByActivated(activated).stream().map(jobMapper::toDto).toList();
    }

    @Override
    public Page<JobDto> findByActivated(boolean activated, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return jobRepository.findByActivated(activated, pageable).map(jobMapper::toDto);
    }

    @Override
    public List<JobDto> findByCompanyIdAndActivated(Long companyId, boolean activated) {
        return jobRepository.findByCompanyIdAndActivated(companyId, activated).stream().map(jobMapper::toDto).toList();

    }

    @Override
    public Page<JobDto> findByCompanyIdAndActivated(Long companyId, boolean activated, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return jobRepository.findByCompanyIdAndActivated(companyId, activated, pageable).map(jobMapper::toDto);
    }

    @Override
    public List<JobDto> findByCompanyIdAndValidated(Long companyId, boolean validated) {
        return jobRepository.findByCompanyIdAndValidated(companyId, validated).stream().map(jobMapper::toDto).toList();
    }

    @Override
    public Page<JobDto> findByCompanyIdAndValidated(Long companyId, boolean validated, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return jobRepository.findByCompanyIdAndValidated(companyId, validated, pageable).map(jobMapper::toDto);
    }

    @Override
    public List<JobDto> findByCompanyIdAndValidatedAndActivated(Long companyId, boolean validated, boolean activated) {
        return jobRepository.findByCompanyIdAndValidatedAndActivated(companyId, validated, activated).stream().map(jobMapper::toDto).toList();
    }

    @Override
    public Page<JobDto> findByCompanyIdAndValidateAndActivated(Long companyId, boolean validated, boolean activated, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return jobRepository.findByCompanyIdAndValidatedAndActivated(companyId, validated, activated, pageable).map(jobMapper::toDto);
    }


    @Override
    public Page<JobDto> filter(Long sectorId, Long availabilityId, Long salaryId, CustomPageRequest pageRequest) {
        Specification<Job> spec = (root, cq, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (pageRequest.getQuery() != null && !pageRequest.getQuery().isEmpty()) {
                String query = "%" + pageRequest.getQuery().toLowerCase() + "%";

                Predicate titlePredicate = cb.like(cb.lower(root.get("title")), query);
                Predicate professionPredicate = cb.like(cb.lower(root.get("profession")), query);

                predicates.add(cb.or(titlePredicate, professionPredicate));
            }
            if (pageRequest.getLocation() != null && !pageRequest.getLocation().isEmpty()) {
                String location = "%" + pageRequest.getLocation().toLowerCase() + "%";
                predicates.add(cb.like(cb.lower(root.get("location").get("name")), location));
            }

            if (sectorId != null) {
                predicates.add(cb.equal(root.get("sector").get("id"), sectorId));
            }
            if (availabilityId != null) {
                predicates.add(cb.equal(root.get("availability").get("id"), availabilityId));
            }
            if (salaryId != null) {
                predicates.add(cb.equal(root.get("salary").get("id"), salaryId));
            }
            predicates.add(cb.equal(root.get("validated"), true));
            predicates.add(cb.equal(root.get("activated"), true));

            return cb.and(predicates.toArray(new Predicate[0]));
        };
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return jobRepository.findAll(spec, pageable).map(jobMapper::toDto);
    }

    @Override
    public List<JobDto> findExpiredByCompanyId(Long id) {
        return jobRepository.findExpiredByCompanyId(id).stream().map(jobMapper::toDto).toList();
    }

    @Override
    public Page<JobDto> findExpiredByCompanyId(Long id, CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return jobRepository.findExpiredByCompanyId(id, pageable).map(jobMapper::toDto);
    }

}
