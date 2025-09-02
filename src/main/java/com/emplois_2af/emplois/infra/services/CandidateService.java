package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.CandidateDto;
import com.emplois_2af.emplois.application.mappers.CandidateMapper;
import com.emplois_2af.emplois.application.mappers.DiplomaMapper;
import com.emplois_2af.emplois.application.mappers.ExperienceMapper;
import com.emplois_2af.emplois.application.mappers.ref.LocationMapper;
import com.emplois_2af.emplois.application.services.ICandidateService;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import com.emplois_2af.emplois.domain.Candidate;
import com.emplois_2af.emplois.domain.ref.*;
import com.emplois_2af.emplois.infra.repositories.ICandidateRepository;
import com.emplois_2af.emplois.infra.repositories.IDiplomaRepository;
import com.emplois_2af.emplois.infra.repositories.IExperienceRepository;
import com.emplois_2af.emplois.infra.repositories.ref.*;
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
public class CandidateService implements ICandidateService {
    @Autowired
    private ICandidateRepository candidateRepository;
    @Autowired
    private IDiplomaRepository diplomaRepository;
    @Autowired
    private IExperienceRepository experienceRepository;
    @Autowired
    private ILocationRepository locationRepository;
    @Autowired
    private IProfessionRepository professionRepository;

    @Autowired
    private IAvailabilityRepository availabilityRepository;

    @Autowired
    private ISalaryRepository salaryRepository;
    @Autowired
    private ILevelRepository levelRepository;
    @Autowired
    private ISalaryRepository salaryRepository;
    @Autowired
    private IAvailabilityRepository availabilityRepository;

    @Autowired
    private ITitleRepository titleRepository;
    @Autowired
    private ICountryRepository countryRepository;
    @Autowired
    private IMaritalStatusRepository maritalStatusRepository;

    @Autowired
    private DiplomaMapper diplomaMapper;
    @Autowired
    private LocationMapper locationMapper;
    @Autowired
    private ExperienceMapper experienceMapper;
    @Autowired
    private CandidateMapper candidateMapper;

    @Override
    public CandidateDto create(CandidateDto candidateDto) {
        Level level = candidateDto.getLevel() != null ? levelRepository.findById(candidateDto.getLevel().getId()).orElse(null) : null;
        Candidate candidate = Candidate.builder()
                .firstname(candidateDto.getFirstname())
                .lastname(candidateDto.getLastname())
                .username(candidateDto.getUsername())
                .level(level)
                .profession(candidateDto.getProfession())
                .email(candidateDto.getEmail())
                .password(candidateDto.getPassword())
                .dateOfBirth(candidateDto.getDateOfBirth())
                .phone(candidateDto.getPhone())
                .emailVerifiedAt(Instant.now())
                .createdAt(Instant.now())
                .verificationCode(generateVerificationCode())
                .smsVerificationCode(generateSmsVerificationCode())
                .lastLogin(Instant.now())
                .emailVerified(false)
                .location(candidateDto.getLocation())
                .createdBy("")
                .createdAt(Instant.now())
                .build();

        return candidateMapper.toDto(candidateRepository.save(candidate));
    }

    @Override
    public List<CandidateDto> findByUserId(Long id) {
        return null;
    }

    @Override
    public CandidateDto findById(Long id) {
        return candidateMapper.toDto(candidateRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Candidate not found with id: " + id)));
    }

    @Override
    public List<CandidateDto> findAll() {
        return candidateRepository.findAll().stream().map(candidateMapper::toDto).toList();
    }

    @Override
    public Page<CandidateDto> search(CustomPageRequest pageRequest) {
        Sort sort = pageRequest.getSortDirection().equalsIgnoreCase("desc")
                ? Sort.by(pageRequest.getSortField()).descending()
                : Sort.by(pageRequest.getSortField()).ascending();
        Pageable pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize(), sort);
        return candidateRepository.findAll(pageable).map(candidateMapper::toDto);
    }

    @Override
    public CandidateDto update(CandidateDto candidateDto) {
        Level level = candidateDto.getLevel() != null ? levelRepository.findById(candidateDto.getLevel().getId()).orElse(null) : null;
        Candidate candidate = candidateRepository.findById(candidateDto.getId()).orElseThrow(() -> new IllegalArgumentException("Candidate not found with id: " + candidateDto.getId()));
        candidate.setFirstname(candidateDto.getFirstname());
        candidate.setLastname(candidateDto.getLastname());
        candidate.setProfession(candidate.getProfession());
        candidate.setEmail(candidateDto.getEmail());
        candidate.setProfession(candidateDto.getProfession());
        candidate.setLevel(level);
        candidate.setPassword(candidateDto.getPassword());
        candidate.setDateOfBirth(candidateDto.getDateOfBirth());
        candidate.setPhone(candidateDto.getPhone());
        candidate.setUsername(candidateDto.getUsername());
        candidate.setLocation(candidateDto.getLocation());

        return candidateMapper.toDto(candidateRepository.save(candidate));
    }

    @Override
    public boolean delete(Long id) {
        candidateRepository.deleteById(id);
        return true;
    }

    private String generateVerificationCode() {
        return java.util.UUID.randomUUID().toString();
    }

    private Long generateSmsVerificationCode() {
        return 100000L + (long) (Math.random() * 900000L);
    }

    @Override
    public CandidateDto updateProfile(CandidateDto candidateDto) {

        Title title = candidateDto.getGender() != null ? titleRepository.findById(candidateDto.getGender().getId()).orElse(null) : null;
        MaritalStatus maritalStatus = candidateDto.getMaritalStatus() != null ? maritalStatusRepository.findById(candidateDto.getMaritalStatus().getId()).orElse(null) : null;
        Country country = candidateDto.getCitizenship() != null ? countryRepository.findById(candidateDto.getCitizenship().getId()).orElse(null) : null;
        Candidate candidate = candidateRepository.findById(candidateDto.getId()).orElseThrow(() -> new IllegalArgumentException("Candidate not found with id: " + candidateDto.getId()));
        candidate.setFirstname(candidateDto.getFirstname());
        candidate.setLastname(candidateDto.getLastname());
        candidate.setPhone(candidateDto.getPhone());
        candidate.setAddress(candidateDto.getAddress());
        candidate.setDateOfBirth(candidateDto.getDateOfBirth());
        candidate.setGender(title);
        candidate.setCitizenship(country);
<<<<<<< HEAD
        candidate.setLocation(candidateDto.getLocation());
        candidate.setMaritalStatus(maritalStatus);
        if(candidateDto.getAvatarId() != null) candidate.setAvatarId(candidateDto.getAvatarId());
=======
        candidate.setLocation(location);
        candidate.setMaritalStatus(maritalStatus);

        return candidateMapper.toDto(candidateRepository.save(candidate));

    }

    @Override
    public CandidateDto updateProfessional(CandidateDto candidateDto) {

        Profession profession = candidateDto.getProfession() != null ? professionRepository.findById(candidateDto.getProfession().getId()).orElse(null) : null;
        Level level = candidateDto.getLevel() != null ? levelRepository.findById(candidateDto.getLevel().getId()).orElse(null) : null;
        Availability availability = candidateDto.getAvailability() != null ? availabilityRepository.findById(candidateDto.getAvailability().getId()).orElse(null) : null;
        Salary salary = candidateDto.getSalary() != null ? salaryRepository.findById(candidateDto.getSalary().getId()).orElse(null) : null;
        Candidate candidate = candidateRepository.findById(candidateDto.getId()).orElseThrow(() -> new IllegalArgumentException("Candidate not found with id: " + candidateDto.getId()));
        candidate.setProfession(profession);
        candidate.setLevel(level);
        candidate.setSalary(salary);
        candidate.setAvailability(availability);
        candidate.setCurrentJob(candidateDto.getCurrentJob());
        candidate.setDescription(candidateDto.getDescription());


        return candidateMapper.toDto(candidateRepository.save(candidate));

    }


    @Override
    public CandidateDto updateNetwork(CandidateDto candidateDto) {

        Candidate candidate = candidateRepository.findById(candidateDto.getId()).orElseThrow(() -> new IllegalArgumentException("Candidate not found with id: " + candidateDto.getId()));
        candidate.setFacebook(candidateDto.getFacebook());
        candidate.setTwitter(candidateDto.getTwitter());
        candidate.setLinkedin(candidateDto.getLinkedin());
        candidate.setPinterest(candidateDto.getPinterest());
>>>>>>> 71151d8292eca0a43c8c9d777f05f92d343bb307

        return candidateMapper.toDto(candidateRepository.save(candidate));

    }

    @Override
    public CandidateDto updateProfessionalProfile(CandidateDto candidateDto) {
        Level level = candidateDto.getLevel() != null ? levelRepository.findById(candidateDto.getLevel().getId()).orElse(null) : null;
        Availability availability = candidateDto.getAvailability() != null ? availabilityRepository.findById(candidateDto.getAvailability().getId()).orElse(null) : null;
        Salary salary = candidateDto.getSalary() != null ? salaryRepository.findById(candidateDto.getSalary().getId()).orElse(null) : null;
        Candidate candidate = candidateRepository.findById(candidateDto.getId()).orElseThrow(() -> new IllegalArgumentException("Candidate not found with id: " + candidateDto.getId()));
        candidate.setCurrentJob(candidateDto.getCurrentJob());
        candidate.setDescription(candidateDto.getDescription());
        candidate.setProfession(candidateDto.getProfession());
        candidate.setAvailability(availability);
        candidate.setSalary(salary);
        candidate.setLevel(level);

        return candidateMapper.toDto(candidateRepository.save(candidate));
    }

    @Override
    public CandidateDto updateNetworkProfile(CandidateDto candidateDto) {

        Candidate candidate = candidateRepository.findById(candidateDto.getId()).orElseThrow(() -> new IllegalArgumentException("Candidate not found with id: " + candidateDto.getId()));
        candidate.setFacebook(candidateDto.getFacebook());
        candidate.setTwitter(candidateDto.getTwitter());
        candidate.setLinkedin(candidateDto.getLinkedin());
        candidate.setPinterest(candidateDto.getPinterest());

        return candidateMapper.toDto(candidateRepository.save(candidate));

    }

    @Override
    public CandidateDto findByEmail(String email) {
        return candidateMapper.toDto(candidateRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Company not found with email: " + email)));
    }


}
