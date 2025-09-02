package com.emplois_2af.emplois.application.controllers;

import com.emplois_2af.emplois.application.dtos.CandidateDto;
import com.emplois_2af.emplois.application.dtos.DocumentDto;
import com.emplois_2af.emplois.application.dtos.UserDto;
import com.emplois_2af.emplois.application.dtos.ref.*;
import com.emplois_2af.emplois.application.services.*;
import com.emplois_2af.emplois.application.services.ref.*;
import com.emplois_2af.emplois.application.utils.CustomPageRequest;
import lombok.Data;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;
import java.util.List;

@Data
@RestController
@RequestMapping("/candidates")
public class CandidateController {

    @Autowired
    private ICandidateService candidateService;
    @Autowired
    private IDocumentService documentService;
    @Autowired
    private IDiplomaService diplomaService;
    @Autowired
    private ISkillsService skillsService;
    @Autowired
    private IExperienceService experienceService;
    @Autowired
    private ILocationService locationService;
    @Autowired
    private ICountryService countryService;
    @Autowired
    private ITitleService titleService;
    @Autowired
    private IAuthService authService;
    @Autowired
    private ILevelService levelService;
    @Autowired
    private IFileService fileService;


    @PostMapping
    public CandidateDto create(
            @RequestParam("firstname") String firstname,
            @RequestParam("lastname") String lastname,

            @RequestParam("profession") String profession,
            @RequestParam("level") Long levelId,
            @RequestParam("username") String username,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam("dateOfBirth") Instant dateOfBirth,
            @RequestParam("phone") String phone,
            @RequestParam("location") String location,
            @RequestParam("smsVerificationCode") Long smsVerificationCode,
            @RequestParam("verificationCode") String verificationCode,
            @RequestParam("citizenshipId") Long citizenshipId,
            @RequestParam("titleId") Long titleId,
            @RequestParam("maritalStatusId") Long maritalStatusId
    ) {
        LevelDto level = LevelDto.builder().id(levelId).build();
        CountryDto country = CountryDto.builder().id(citizenshipId).build();
        TitleDto title = TitleDto.builder().id(titleId).build();
        MaritalStatusDto maritalStatus = MaritalStatusDto.builder().id(maritalStatusId).build();
        CandidateDto candidateDto = CandidateDto.builder()

                .firstname(firstname)
                .lastname(lastname)
                .username(username)
                .email(email)
                .citizenship(country)
                .gender(title)
                .maritalStatus(maritalStatus)
                .level(level)
                .profession(profession)
                .smsVerificationCode(smsVerificationCode)
                .verificationCode(verificationCode)
                .password(password)
                .dateOfBirth(dateOfBirth)
                .phone(phone)
                .location(location)
                .build();
        return candidateService.create(candidateDto);
    }

    @GetMapping("/{id}/show")
    public CandidateDto findById(@PathVariable Long id) {
        return candidateService.findById(id);
    }

    @GetMapping
    public List<CandidateDto> findAll() {
        return candidateService.findAll();
    }

    @GetMapping("/search")
    public Page<CandidateDto> search(CustomPageRequest pageRequest) {
        return candidateService.search(pageRequest);
    }

    @PutMapping("")
    public CandidateDto update(
            @PathVariable Long id,
            @RequestParam("firstname") String firstname,
            @RequestParam("lastname") String lastname,
            @RequestParam("username") String username,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam("dateOfBirth") Instant dateOfBirth,
            @RequestParam("phone") String phone,
            @RequestParam("location") String location,
            @RequestParam("profession") String profession,
            @RequestParam("levelId") Long levelId,
            @RequestParam("citizenshipId") Long citizenshipId,
            @RequestParam("titleId") Long titleId,
            @RequestParam("maritalStatusId") Long maritalStatusId


    ) {
        LevelDto level = LevelDto.builder().id(levelId).build();
        CountryDto country = CountryDto.builder().id(citizenshipId).build();
        TitleDto title = TitleDto.builder().id(titleId).build();
        MaritalStatusDto maritalStatus = MaritalStatusDto.builder().id(maritalStatusId).build();
        CandidateDto candidateDto = CandidateDto.builder()
                .id(id)
                .firstname(firstname)
                .lastname(lastname)
                .username(username)
                .email(email)
                .level(level)
                .maritalStatus(maritalStatus)
                .gender(title)
                .citizenship(country)
                .profession(profession)
                .password(password)
                .dateOfBirth(dateOfBirth)
                .phone(phone)
                .location(location)
                .build();
        return candidateService.update(candidateDto);
    }


    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return candidateService.delete(id);
    }
    @PutMapping("/updateProfile")
    public CandidateDto updateProfile(
            @RequestParam("firstname") String firstname,
            @RequestParam("lastname") String lastname,
            @RequestParam("phone") String phone,
            @RequestParam("address") String address,
            @RequestParam("dateOfBirth") Instant dateOfBirth,
            @RequestParam("location") String location,
            @RequestParam("citizenshipId") Long citizenshipId,
            @RequestParam("genderId") Long genderId,
            @RequestParam("maritalStatusId") Long maritalStatusId,
            @RequestParam(value = "avatar", required = false) MultipartFile avatar,
            Authentication authentication
    ) throws AuthenticationException {
        CountryDto country = CountryDto.builder().id(citizenshipId).build();
        TitleDto title = TitleDto.builder().id(genderId).build();
        MaritalStatusDto maritalStatus = MaritalStatusDto.builder().id(maritalStatusId).build();
        UserDto currentUser = authService.connectedUser(authentication);
        CandidateDto candidateDto = CandidateDto.builder()
                .id(currentUser.getId())
                .firstname(firstname)
                .lastname(lastname)
                .dateOfBirth(dateOfBirth)
                .phone(phone)
                .address(address)
                .maritalStatus(maritalStatus)
                .location(location)
                .citizenship(country)
                .gender(title)
                .maritalStatus(maritalStatus)
                .build();
        if (avatar != null) {
                String path = fileService.storeFile( "candidates/"+candidateDto.getId(), avatar);
                if (path != null) {
                    DocumentDto d = documentService.create( DocumentDto.builder()
                            .title("Avatar")
                            .path(path)
                            .ownerId(candidateDto.getId())
                            .build()) ;
                    candidateDto.setAvatarId(d.getId());
                }
        }

        return candidateService.updateProfile(candidateDto);
    }

<<<<<<< HEAD
    @PutMapping("/updateProfessionalProfile")
    public CandidateDto updateProfessionalProfile(
=======
    @PutMapping("/updateProfessional")
    public CandidateDto updateProfessional(
>>>>>>> 71151d8292eca0a43c8c9d777f05f92d343bb307
            @RequestParam("currentJob") String currentJob,
            @RequestParam("description") String description,
            @RequestParam("profession") String profession,
            @RequestParam("levelId") Long levelId,
            @RequestParam("availabilityId") Long availabilityId,
            @RequestParam("salaryId") Long salaryId,
            Authentication authentication
    ) throws AuthenticationException {
<<<<<<< HEAD
=======
        ProfessionDto profession = ProfessionDto.builder().id(professionId).build();
>>>>>>> 71151d8292eca0a43c8c9d777f05f92d343bb307
        AvailabilityDto availability = AvailabilityDto.builder().id(availabilityId).build();
        SalaryDto salary = SalaryDto.builder().id(salaryId).build();
        LevelDto level = LevelDto.builder().id(levelId).build();
        UserDto currentUser = authService.connectedUser(authentication);
        CandidateDto candidateDto = CandidateDto.builder()
                .id(currentUser.getId())
                .currentJob(currentJob)
                .description(description)
                .profession(profession)
                .level(level)
                .salary(salary)
                .availability(availability)
                .build();
<<<<<<< HEAD
        return candidateService.updateProfessionalProfile(candidateDto);
=======
        return candidateService.updateProfessional(candidateDto);
    }

    @PutMapping("/updateNetwork")
    public CandidateDto updateNetwork(
            @RequestParam("facebook") String facebook,
            @RequestParam("twitter") String twitter,
            @RequestParam("pinterest") String pinterest,
            @RequestParam("linkedin") String linkedin,
            Authentication authentication
    ) throws AuthenticationException {
        UserDto currentUser = authService.connectedUser(authentication);
        CandidateDto candidateDto = CandidateDto.builder()
                .id(currentUser.getId())
                .facebook(facebook)
                .twitter(twitter)
                .pinterest(pinterest)
                .linkedin(linkedin)
                .build();
        return candidateService.updateNetwork(candidateDto);
>>>>>>> 71151d8292eca0a43c8c9d777f05f92d343bb307
    }

    @PutMapping("/updateNetworkProfile")
    public CandidateDto updateNetworkProfile(
            @RequestParam("facebook") String facebook,
            @RequestParam("twitter") String twitter,
            @RequestParam("pinterest") String pinterest,
            @RequestParam("linkedin") String linkedin,
            Authentication authentication
    ) throws AuthenticationException {
        UserDto currentUser = authService.connectedUser(authentication);
        CandidateDto candidateDto = CandidateDto.builder()
                .id(currentUser.getId())
                .facebook(facebook)
                .twitter(twitter)
                .pinterest(pinterest)
                .linkedin(linkedin)
                .build();
        return candidateService.updateNetworkProfile(candidateDto);
    }


    @PutMapping("/updatePassword")
    public CandidateDto updateNetworkProfile(
            @RequestParam("password") String password,
            Authentication authentication
    ) throws AuthenticationException {
        UserDto currentUser = authService.connectedUser(authentication);
        CandidateDto candidateDto = CandidateDto.builder()
                .id(currentUser.getId())
                .password(password)
                .build();
        return authService.updateCandidatePassword(candidateDto);
    }

}
